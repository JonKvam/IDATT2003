package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.PortfolioView;
import edu.ntnu.prog2.view.SellStockView;
import java.math.RoundingMode;

/**
 * Controller responsible for handling the portfolio view.
 *
 * <p>This controller gives the {@link PortfolioView} information
 *  about the owned stocks, managing navigation and opening overlay windows</p>
 *
 * @author Nicolai
 */
public class PortfolioController {
  private final Player player;
  private final Exchange exchange;
  private final PortfolioView view;
  private final GameController gameController;
  private final App app;

  /**
   * Constructor for PortfolioCOntroller.
   *
   * @param view the PortfolioView
   * @param player the player to commit actions
   * @param exchange exchange for which actions occur
   * @param gameController the controller used for game actions
   * @param app the application used for navigating between views
   */
  public PortfolioController(
          PortfolioView view,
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
    view.setShareCellFactory(this::showSellWindow);
    setupActions();
  }

  private void setupView() {
    view.getPortfolioList().getItems().clear();
    view.getPortfolioList().getItems().setAll(player.getPortfolio().getShares());
    view.getMoneyLabel().setText("Money: $" + player.getMoney().setScale(2, RoundingMode.DOWN));
    view.getNetWorthLabel().setText(
            "Net Worth: $" + player.getNetWorth().setScale(2, RoundingMode.DOWN)
    );
    view.getWeekLabel().setText("Week: " + exchange.getWeek());
    view.getStatusLabel().setText("Trading Status: " + player.getTradingStatus());
  }

  private void setupActions() {
    view.getExchangeBtn().setOnAction(
            e -> app.switchToMainView(gameController, player, exchange)
    );

    view.getTransactionBtn().setOnAction(
            e -> app.switchToTransactionView(gameController, player, exchange)
    );
  }

  private void showSellWindow(Share share) {
    SellStockView sellView = new SellStockView();
    sellView.setShareInfo(share);
    new SellStockController(
            this,
            view,
            sellView,
            share,
            player,
            exchange,
            gameController,
            app
    );
    view.showOverlay(sellView);
  }

  /**
   * Method for refreshing the portfolio view.
   */
  public void refreshPortfolio() {
    view.getPortfolioList().getItems().setAll(player.getPortfolio().getShares());

    view.getMoneyLabel().setText("Money: $" + player.getMoney().setScale(2, RoundingMode.DOWN));
    view.getNetWorthLabel().setText(
            "Net Worth: $" + player.getNetWorth().setScale(2, RoundingMode.DOWN)
    );
    view.getStatusLabel().setText("Trading Status: " + player.getTradingStatus());
  }
}
