package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.PortfolioView;
import javafx.scene.control.Alert;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PortfolioController {
  private final Player player;
  private final Exchange exchange;
  private final PortfolioView view;
  private final GameController gameController;
  private final App app;

  public PortfolioController(PortfolioView view, Player player, Exchange exchange, GameController gameController, App app) {
    this.view = view;
    this.player = player;
    this.exchange = exchange;
    this.gameController = gameController;
    this.app = app;

    setupView();
    setupActions();
  }

  private void setupView() {
    view.getPortfolioList().getItems().setAll(player.getPortfolio().getShares());
    view.getMoneyLabel().setText("Money: $" + player.getMoney().setScale(2, RoundingMode.DOWN));
    view.getNetWorthLabel().setText("Net Worth: $" + player.getNetWorth().setScale(2, RoundingMode.DOWN));
    view.getWeekLabel().setText("Week: " + exchange.getWeek());

  }

  private void setupActions() {
    view.getExchangeBtn().setOnAction(e -> {
      app.switchToMainView(gameController, player, exchange);
    });

    view.getTransactionBtn().setOnAction(e -> {
      app.switchToTransactionView(gameController, player, exchange);
    });
  }

  private void refresh() {
    setupView();
    view.getPortfolioList().refresh();
  }
}
