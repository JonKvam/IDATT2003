package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.SellStockView;
import javafx.scene.control.Alert;

import java.math.BigDecimal;

public class SellStockController {
  private SellStockView sellStockView;
  private Share share;
  private Player player;
  private Exchange exchange;
  private GameController gameController;
  private App app;

  public SellStockController(
          SellStockView view,
          Share share,
          Player player,
          Exchange exchange,
          GameController gameController,
          App app) {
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
      try {
        BigDecimal quantity = new BigDecimal(sellStockView.getQuantityTextField().getText());
        if (quantity.compareTo(BigDecimal.ZERO) <= 0) {
          throw new IllegalArgumentException();
        }

        if (quantity.compareTo(share.getQuantity()) > 0) {
          app.showPopupMessage("You do not own that many shares", Alert.AlertType.ERROR);
          return;
        }

        if (quantity.compareTo(share.getQuantity()) == 0) {
          gameController.sellShare(share);
        } else {
          BigDecimal remainingQuantity = share.getQuantity().subtract(quantity);
          player.getPortfolio().removeShare(share);
          Share soldShare = new Share(share.getStock(), quantity, share.getPurchasePrice());
          gameController.sellShare(soldShare);
          Share remainingShare = new Share(share.getStock(), remainingQuantity, share.getPurchasePrice());
          player.getPortfolio().addShare(remainingShare);
        }
        app.showPopupMessage("Sale successful", Alert.AlertType.INFORMATION);
        app.switchToPortfolioView(gameController, player, exchange);
      } catch (Exception ex) {
        app.showPopupMessage("Invalid quantity", Alert.AlertType.ERROR);
      }
    });

    sellStockView.getBackBtn().setOnAction(event ->
            app.switchToPortfolioView(gameController, player, exchange)
    );

    sellStockView.getQuantityTextField().textProperty().addListener((observable, oldValue, newValue) -> {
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
      sellStockView.getQuantityTextField().setText("Gross value: $0");
      sellStockView.getCommissionLabel().setText("Commission: $0");
      sellStockView.getNetValueLabel().setText("Net value: $0");
    }

    BigDecimal quantity = new BigDecimal(text);
    BigDecimal grossValue = share.getStock().getSalesPrice().multiply(quantity).setScale(2, BigDecimal.ROUND_HALF_UP);
    BigDecimal commission = grossValue.multiply(new BigDecimal("0.01").setScale(2, BigDecimal.ROUND_HALF_UP));
    BigDecimal netValue = grossValue.subtract(commission).setScale(2, BigDecimal.ROUND_HALF_UP);

    sellStockView.getGrossValueLabel().setText("Gross value: $" + grossValue);
    sellStockView.getCommissionLabel().setText("Commission: $" + commission);
    sellStockView.getNetValueLabel().setText("Net value: $" + netValue);
  }
}
