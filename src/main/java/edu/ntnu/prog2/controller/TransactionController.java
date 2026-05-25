package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.TransactionView;

import java.math.RoundingMode;

public class TransactionController {
  private final TransactionView view;
  private final Player player;
  private final Exchange exchange;
  private final GameController gameController;
  private final App app;

  public TransactionController(
          TransactionView view,
          Player player,
          Exchange exchange,
          GameController gameController,
          App app
  ) {
    this.view = view;
    this.player = player;
    this.exchange = exchange;
    this.gameController = gameController;
    this.app = app;

    setupView();
    view.initializeTransactionList();
    setupActions();
  }

  private void setupView() {
    view.getMoneyLabel().setText("Money: $" + player.getMoney().setScale(2, RoundingMode.DOWN));
    view.getNetWorthLabel().setText("Net Worth: $" + player.getNetWorth().setScale(2, RoundingMode.DOWN));
    view.getWeekLabel().setText("Week: " + exchange.getWeek());
    view.getTransactionList().getItems().setAll(player.getTransactionArchive().getAllTransactions());
  }

  private void setupActions() {
    view.getExchangeBtn().setOnAction(e -> app.switchToMainView(gameController, player, exchange));
    view.getPortfolioBtn().setOnAction(e -> app.switchToPortfolioView(gameController, player, exchange));
  }
}
