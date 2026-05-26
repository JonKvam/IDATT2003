package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.factory.ReceiptFactory;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.ReceiptData;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.MainView;
import edu.ntnu.prog2.view.ReceiptView;
import edu.ntnu.prog2.view.StockView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javafx.scene.control.Alert;

/**
 * Controller responsible for handling the stock view.
 *
 *  <p>This controller gives the {@link StockView} information
 *  about the stock being bought, managing navigation and handles
 *  user interactions</p>
 *
 * @author Nicolai
 */
public class StockController {
  private final MainView mainView;
  private final StockView stockView;
  private final Stock stock;
  private final Player player;
  private final Exchange exchange;
  private final GameController gameController;
  private final App app;

  /**
   * Constructor for StockController.
   *
   * @param mainView the main view that displays the stock overlay
   * @param view the StockView
   * @param stock the stock selected for the purchase
   * @param player the player to commit actions
   * @param exchange exchange for which actions occur
   * @param gameController the controller used for game actions
   * @param app the application used for navigating between views
   */
  public StockController(
          MainView mainView,
          StockView view,
          Stock stock,
          Player player,
          Exchange exchange,
          GameController gameController,
          App app) {
    this.mainView = mainView;
    this.stockView = view;
    this.stock = stock;
    this.player = player;
    this.exchange = exchange;
    this.gameController = gameController;
    this.app = app;

    setupView();
    setupActions();
  }

  private void setupView() {
    stockView.setStockInfo(stock);
  }

  private void setupActions() {
    stockView.getBuyBtn().setOnAction(event -> {
      try {
        BigDecimal quantity = new BigDecimal(stockView.getQuantityTextField().getText());
        if (quantity.compareTo(BigDecimal.ZERO) <= 0) {
          app.showPopupMessage("You must buy at least 1 share", Alert.AlertType.ERROR);
          return;
        }
        gameController.buyStock(stock.getSymbol(), quantity);

        BigDecimal totalCost = stock.getSalesPrice().multiply(quantity)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal commission = totalCost.multiply(new BigDecimal("0.005"))
                .setScale(2, RoundingMode.HALF_UP);

        Share purchasedShare = new Share(stock, quantity, stock.getSalesPrice());

        ReceiptData receiptData = ReceiptFactory.createPurchaseReceipt(
                purchasedShare,
                exchange.getWeek(),
                commission,
                totalCost.add(commission)
        );

        ReceiptView receiptView = new ReceiptView();

        new ReceiptController(receiptView, receiptData);

        mainView.showReceiptOverlay(receiptView);

      } catch (Exception ex) {
        app.showPopupMessage(
                "You do not have the sufficient funds to proceed with this purchase",
                Alert.AlertType.ERROR
        );
      }
    });

    stockView.getBackBtn().setOnAction(event -> {
      app.switchToMainView(gameController, player, exchange);
    });

    stockView.getQuantityTextField()
            .textProperty()
            .addListener((observable, oldValue, newValue) -> {
              if (!newValue.matches("\\d*")) {
                stockView.getQuantityTextField().setText(newValue.replaceAll("\\D", ""));
              }
              updatePurchaseInfo();
            });

    stockView.getIncreaseBtn().setOnAction(event -> {
      String text = stockView.getQuantityTextField().getText();
      int value = text.isEmpty() ? 0 : Integer.parseInt(text);
      value++;
      stockView.getQuantityTextField().setText(String.valueOf(value));
      updatePurchaseInfo();
    });

    stockView.getDecreaseBtn().setOnAction(event -> {
      String text = stockView.getQuantityTextField().getText();
      int value = text.isEmpty() ? 0 : Integer.parseInt(text);
      if (value > 0) {
        value--;
      }
      stockView.getQuantityTextField().setText(String.valueOf(value));
      updatePurchaseInfo();
    });

    stockView.getMaxBtn().setOnAction(event -> {
      BigDecimal commissionRate = new BigDecimal("1.005");
      BigDecimal pricePerShare = stock.getSalesPrice().multiply(commissionRate);
      BigDecimal maxShares = player.getMoney().divide(pricePerShare, 0, RoundingMode.DOWN);
      stockView.getQuantityTextField().setText(String.valueOf(maxShares));
      updatePurchaseInfo();
    });

    stockView.getMinBtn().setOnAction(event -> {
      stockView.getQuantityTextField().setText(String.valueOf(BigDecimal.ONE));
      updatePurchaseInfo();
    });
  }

  private void updatePurchaseInfo() {
    String text = stockView.getQuantityTextField().getText();

    if (text == null || text.isEmpty()) {
      stockView.getQuantityTextField().setText("Total cost: $0");
      stockView.getCommissionLabel().setText("Commission: $0");
      stockView.getRemainingMoneyLabel()
              .setText("Remaining money: $" + player.getMoney()
              .setScale(2, RoundingMode.HALF_UP));
    }

    assert text != null;
    BigDecimal quantity = new BigDecimal(text);

    BigDecimal totalCost = stock.getSalesPrice()
            .multiply(quantity)
            .setScale(2, RoundingMode.HALF_UP);

    BigDecimal commission = totalCost.multiply(new BigDecimal("0.005"))
            .setScale(2, RoundingMode.HALF_UP);

    BigDecimal totalPurchase = totalCost.add(commission)
            .setScale(2, RoundingMode.HALF_UP);

    BigDecimal remainingMoney = player.getMoney()
            .subtract(totalPurchase)
            .setScale(2, RoundingMode.HALF_UP);

    stockView.getTotalCostLabel().setText("Total cost: $" + totalCost);
    stockView.getCommissionLabel().setText("Commission: $" + commission);
    stockView.getRemainingMoneyLabel().setText("Remaining balance: $" + remainingMoney);

  }
}
