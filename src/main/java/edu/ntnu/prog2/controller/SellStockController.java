package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.factory.ReceiptFactory;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.ReceiptData;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.PortfolioView;
import edu.ntnu.prog2.view.ReceiptView;
import edu.ntnu.prog2.view.SellStockView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javafx.scene.control.Alert;

/**
 * Controller responsible for handling the sell stock view.
 *
 *  <p>This controller gives the {@link SellStockView} information
 *  about the stock being sold and managing navigation and handles
 *  user interactions</p>
 *
 * @author Nicolai
 */
public class SellStockController {
  private final SellStockView sellStockView;
  private final PortfolioView portfolioView;
  private final PortfolioController portfolioController;
  private final Share share;
  private final Player player;
  private final Exchange exchange;
  private final GameController gameController;
  private final App app;

  /**
   * Constructor for SellStockController.
   *
   * @param portfolioView the portfolio view that displays the sell stock overlay
   * @param view the sellStockView
   * @param share the share selected for the sale
   * @param player the player to commit actions
   * @param exchange exchange for which actions occur
   * @param gameController the controller used for game actions
   * @param app the application used for navigating between views
   */
  public SellStockController(
          PortfolioController portfolioController,
          PortfolioView portfolioView,
          SellStockView view,
          Share share,
          Player player,
          Exchange exchange,
          GameController gameController,
          App app) {
    this.portfolioController = portfolioController;
    this.portfolioView = portfolioView;
    this.sellStockView = view;
    this.share = share;
    this.player = player;
    this.exchange = exchange;
    this.gameController = gameController;
    this.app = app;

    setupView();
    setupActions();
  }

  private void setupView() {
    sellStockView.setShareInfo(share);
  }

  private void setupActions() {
    sellStockView.getSellBtn().setOnAction(event -> {
      BigDecimal quantity = new BigDecimal(sellStockView.getQuantityTextField().getText());
      if (quantity.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException();
      }

      if (quantity.compareTo(share.getQuantity()) > 0) {
        app.showPopupMessage("You do not own that many shares", Alert.AlertType.ERROR);
        return;
      }

      Share soldShare = new Share(share.getStock(), quantity, share.getPurchasePrice());

      BigDecimal grossValue = share.getStock().getSalesPrice()
              .multiply(quantity).setScale(2, RoundingMode.HALF_UP);

      BigDecimal commission = grossValue.multiply(new BigDecimal("0.005"))
              .setScale(2, RoundingMode.HALF_UP);

      BigDecimal netValue = grossValue.subtract(commission);
      BigDecimal purchaseValue = soldShare.getPurchasePrice().multiply(quantity);
      BigDecimal profit = netValue.subtract(purchaseValue);

      gameController.sellShare(soldShare);
      portfolioController.refreshPortfolio();
      ReceiptData receiptData =
              ReceiptFactory.createSaleReceipt(
                      soldShare,
                      exchange.getWeek(),
                      commission,
                      netValue,
                      profit
              );

      ReceiptView receiptView = new ReceiptView();
      new ReceiptController(receiptView, receiptData);

      portfolioView.showReceiptOverlay(receiptView);
    });

    sellStockView.getBackBtn().setOnAction(event ->
            app.switchToPortfolioView(gameController, player, exchange)
    );

    sellStockView.getQuantityTextField()
            .textProperty()
            .addListener((observable, oldValue, newValue) -> {
              if (!newValue.matches("\\d*")) {
                sellStockView.getQuantityTextField().setText(newValue.replaceAll("\\D", ""));
              }
              updateSaleInfo();
            });

    sellStockView.getIncreaseBtn().setOnAction(event -> {
      String text = sellStockView.getQuantityTextField().getText();
      int value = text.isEmpty() ? 0 : Integer.parseInt(text);
      if (value < share.getQuantity().intValue()) {
        value++;
      }
      sellStockView.getQuantityTextField().setText(String.valueOf(value));
      updateSaleInfo();
    });

    sellStockView.getDecreaseBtn().setOnAction(event -> {
      String text = sellStockView.getQuantityTextField().getText();
      int value = text.isEmpty() ? 0 : Integer.parseInt(text);
      if (value > 0) {
        value--;
      }
      sellStockView.getQuantityTextField().setText(String.valueOf(value));
      updateSaleInfo();
    });

    sellStockView.getMaxBtn().setOnAction(event -> {
      sellStockView.getQuantityTextField().setText(share.getQuantity().toPlainString());
      updateSaleInfo();
    });

    sellStockView.getMinBtn().setOnAction(event -> {
      sellStockView.getQuantityTextField().setText(String.valueOf(BigDecimal.ONE));
      updateSaleInfo();
    });
  }

  private void updateSaleInfo() {
    String text = sellStockView.getQuantityTextField().getText();

    if (text == null || text.isEmpty()) {
      sellStockView.getGrossValueLabel().setText("Gross value: $0");
      sellStockView.getCommissionLabel().setText("Commission: $0");
      sellStockView.getNetValueLabel().setText("Net value: $0");
      return;
    }

    BigDecimal quantity = new BigDecimal(text);

    BigDecimal grossValue = share.getStock().getSalesPrice().multiply(quantity)
            .setScale(2, RoundingMode.HALF_UP);

    BigDecimal commission = grossValue.multiply(new BigDecimal("0.01"))
            .setScale(2, RoundingMode.HALF_UP);

    BigDecimal netValue = grossValue.subtract(commission).setScale(2, RoundingMode.HALF_UP);

    sellStockView.getGrossValueLabel().setText("Gross value: $" + grossValue);
    sellStockView.getCommissionLabel().setText("Commission: $" + commission);
    sellStockView.getNetValueLabel().setText("Net value: $" + netValue);
  }
}
