package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.InfoView;
import edu.ntnu.prog2.view.MainView;
import edu.ntnu.prog2.view.StockView;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

/**
 * Controller responsible for handling the main view.
 *
 * <p>This controller gives the {@link MainView} information
 *  about the available stocks, handling search and filtering,
 *  managing navigation and opening overlay windows</p>
 *
 * @author Nicolai
 */
public class MainController {

  private final MainView view;
  private final GameController gameController;
  private final Player player;
  private final Exchange exchange;
  private final App app;

  /**
   * Constructor for MainController.
   *
   * @param view the MainView
   * @param gameController the controller used for game actions
   * @param player the player to commit actions
   * @param exchange exchange for which actions occur
   * @param app the application used for navigating between views
   */
  public MainController(
          MainView view,
          GameController gameController,
          Player player,
          Exchange exchange,
          App app
  ) {
    this.view = view;
    this.gameController = gameController;
    this.player = player;
    this.exchange = exchange;
    this.app = app;

    setupActions();
    view.setStockCellFactory(this::showStockInfo);
    updateStockList();
  }

  private void setupActions() {
    view.getPortfolioBtn().setOnAction(
            event -> app.switchToPortfolioView(gameController, player, exchange)
    );

    view.getTransactionBtn().setOnAction(
            event -> app.switchToTransactionView(gameController, player, exchange)
    );

    view.getNextWeekBtn().setOnAction(
            event -> gameController.nextWeek()
    );

    view.getEndGameBtn().setOnAction(
            event -> endGame()
    );

    view.getSearchField().textProperty().addListener(
            (observable, oldValue, newValue) -> updateStockList()
    );

    view.getFiltering().setOnAction(
            event -> updateStockList()
    );

    view.getInfoBtn().setOnAction(
            event -> showInfoWindow()
    );
  }

  private void showInfoWindow() {
    InfoView infoView = new InfoView();
    new InfoController(infoView, app, gameController, player, exchange);
    view.showInfoOverlay(infoView);
  }

  private void endGame() {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("End game");
    alert.setHeaderText("Are you sure you want to end the game?");
    alert.setContentText(
            "All shares will be sold at the current market price and the game will end"
    );
    Optional<ButtonType> result = alert.showAndWait();

    if (result.isPresent() && result.get() == ButtonType.OK) {
      gameController.sellAllShares();
      app.switchToGameOverView(player, exchange);
    }
  }

  private void updateStockList() {
    String searchText = view.getSearchField().getText();
    List<Stock> stocks;
    if (searchText == null || searchText.isEmpty()) {
      stocks = exchange.getAllStocks();
    } else {
      stocks = exchange.findStocks(searchText);
    }

    switch (view.getFiltering().getValue()) {
      case "Highest price" -> stocks.sort(Comparator.comparing(Stock::getSalesPrice).reversed());
      case "Lowest price" -> stocks.sort(Comparator.comparing(Stock::getSalesPrice));
      default -> stocks.sort(Comparator.comparing(Stock::getSymbol));
    }

    view.getStockList().getItems().setAll(stocks);
  }

  private void showStockInfo(Stock stock) {
    StockView stockView = new StockView();

    new StockController(
            view,
            stockView,
            stock,
            player,
            exchange,
            gameController,
            app
    );

    view.showOverlay(stockView);
  }
}
