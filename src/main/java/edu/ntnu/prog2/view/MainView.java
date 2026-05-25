package edu.ntnu.prog2.view;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.controller.GameController;
import edu.ntnu.prog2.controller.StockController;
import edu.ntnu.prog2.factory.StockHeaderFactory;
import edu.ntnu.prog2.factory.StockListFactory;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.observer.Observer;
import edu.ntnu.prog2.service.Exchange;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import java.math.RoundingMode;
import java.util.function.Consumer;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;



public class MainView extends StackPane implements Observer {
  private final Player player;
  private final Exchange exchange;
  private Label moneyLabel;
  private Label weekLabel;
  private ListView<Stock> bestPerformingStockList;
  private ListView<Stock> worstPerformingStockList;
  private ListView<Stock> stockList;
  private TextField searchField;
  private ComboBox<String> filtering;
  private StackPane overlayPane;
  private Button nextWeekBtn;
  private Button endGameBtn;
  private Button exchangeBtn;
  private Button transactionBtn;
  private Button portfolioBtn;


  public MainView(Player player, Exchange exchange) {
    this.player = player;
    this.exchange = exchange;

    setupUserInterface();
    registerObservers();

    update();
  }

  private void setupUserInterface() {
    VBox contentBox = new VBox(10);
    contentBox.setPadding(new Insets(30));

    exchangeBtn =  new Button(" Stock Exchange");
    transactionBtn =  new Button(" Stock Transaction");
    portfolioBtn =  new Button(" Stock Portfolio");

    HBox topMenu = new HBox(20);
    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn);

    moneyLabel = new Label();
    weekLabel = new Label();

    searchField = new TextField();
    searchField.setPromptText("search for stocks");
    searchField.getStyleClass().add("input-field");

    filtering = new ComboBox<>();
    filtering.setPromptText("Filter stocks");
    filtering.getItems().addAll("Alphabetical", "Highest price", "Lowest price");
    filtering.setValue("Alphabetical");

    stockList = new ListView<>();
    stockList.setFixedCellSize(40);
    stockList.setMaxWidth(Double.MAX_VALUE);
    VBox.setVgrow(stockList, Priority.ALWAYS);
    stockList.getItems().setAll(exchange.getAllStocks());

    HBox mainHeader = StockHeaderFactory.createHeader();

    Label best = new Label("Best Performing Stocks");
    best.getStyleClass().add("p");
    bestPerformingStockList = new ListView<>();
    bestPerformingStockList.setFixedCellSize(40);
    VBox bestBox = new VBox(10);
    HBox bestHeader = StockHeaderFactory.createHeader();
    bestBox.getChildren().addAll(best, bestHeader, bestPerformingStockList);

    Label worst = new Label("Worst Performing Stocks");
    worst.getStyleClass().add("p");
    worstPerformingStockList = new ListView<>();
    worstPerformingStockList.setFixedCellSize(40);
    VBox worstBox = new VBox(10);
    HBox worstHeader = StockHeaderFactory.createHeader();
    worstBox.getChildren().addAll(worst, worstHeader, worstPerformingStockList);

    HBox performanceBox = new HBox(20);
    performanceBox.getChildren().addAll(bestBox, worstBox);

    bestPerformingStockList.prefWidthProperty()
            .bind(performanceBox.widthProperty().divide(2).subtract(10));

    worstPerformingStockList.prefWidthProperty()
            .bind(performanceBox.widthProperty().divide(2).subtract(10));

    nextWeekBtn = new Button("Next Week");
    endGameBtn = new Button("End Game");

    contentBox.getChildren().addAll(
            topMenu,
            weekLabel,
            moneyLabel,
            searchField,
            filtering,
            mainHeader,
            stockList,
            performanceBox,
            nextWeekBtn,
            endGameBtn
    );

    overlayPane = new StackPane();
    overlayPane.setVisible(false);
    overlayPane.getStyleClass().add("overlay-pane");

    getChildren().addAll(contentBox, overlayPane);
  }

  public Button getPortfolioBtn() {
    return portfolioBtn;
  }

  public Button getTransactionBtn() {
    return transactionBtn;
  }

  public Button getNextWeekBtn() {
    return nextWeekBtn;
  }

  public Button getEndGameBtn() {
    return endGameBtn;
  }

  public TextField getSearchField() {
    return searchField;
  }

  public ComboBox<String> getFiltering() {
    return filtering;
  }

  public ListView<Stock> getStockList() {
    return stockList;
  }

  private void registerObservers() {
    player.addObserver(this);
    exchange.addObserver(this);
  }

  public void setStockCellFactory(Consumer<Stock> action) {
    stockList.setCellFactory(StockListFactory.createStockCellFactory(action));
    bestPerformingStockList.setCellFactory(StockListFactory.createStockCellFactory(action));
    worstPerformingStockList.setCellFactory(StockListFactory.createStockCellFactory(action));
  }

  public void showOverlay(StockView stockView) {
    overlayPane.getChildren().clear();
    stockView.setMaxWidth(600);
    stockView.setMaxHeight(600);
    overlayPane.getChildren().add(stockView);
    overlayPane.setVisible(true);
    stockView.getBackBtn().setOnAction(event -> overlayPane.setVisible(false));
  }

  @Override
  public void update() {
    moneyLabel.setText("Money: $" + player.getMoney().setScale(2, RoundingMode.DOWN));
    weekLabel.setText("Week: " + exchange.getWeek());
    bestPerformingStockList.getItems().setAll(exchange.getGainers(10));
    worstPerformingStockList.getItems().setAll(exchange.getLosers(10));
  }
}
