package edu.ntnu.prog2.view;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.controller.GameController;
import edu.ntnu.prog2.controller.StockController;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.observer.Observer;
import edu.ntnu.prog2.service.Exchange;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;



public class MainView extends StackPane implements Observer {
  private final GameController controller;
  private final Player player;
  private final Exchange exchange;
  private final App app;
  private EventHandler<ActionEvent> searchAction;
  private Label moneyLabel;
  private Label weekLabel;
  private ListView<Stock> bestPerformingStockList;
  private ListView<Stock> worstPerformingStockList;
  private ListView<Stock> stockList;
  private TextField searchField;
  private ComboBox<String> filtering;
  private StackPane overlayPane;


  public MainView(App app, GameController controller, Player player, Exchange exchange) {
    this.app = app;
    this.controller = controller;
    this.player = player;
    this.exchange = exchange;

    setupUserInterface();
    registerObservers();
    update();
  }

  private void setupUserInterface() {
    VBox contentBox = new VBox(10);
    contentBox.setPadding(new Insets(30));

    Button exchangeBtn =  new Button(" Stock Exchange");
    Button transactionBtn =  new Button(" Stock Transaction");
    Button portfolioBtn =  new Button(" Stock Portfolio");

    portfolioBtn.setOnAction(e -> {
      app.switchToPortfolioView(controller, player, exchange);
    });

    transactionBtn.setOnAction(e -> {
      app.switchToTransactionView(controller, player, exchange);
    });

    HBox topMenu = new HBox(20);

    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn);

    moneyLabel = new Label();
    weekLabel = new Label();

    Label best = new Label("Best Performing Stocks");
    best.getStyleClass().add("p");
    bestPerformingStockList = new ListView<>();
    bestPerformingStockList.setFixedCellSize(40);
    setupStockListCellFactory(bestPerformingStockList);
    VBox bestBox = new VBox(10);
    HBox bestHeader = createListHeader();
    bestBox.getChildren().addAll(best, bestHeader, bestPerformingStockList);

    Label worst = new Label("Worst Performing Stocks");
    worst.getStyleClass().add("p");
    worstPerformingStockList = new ListView<>();
    worstPerformingStockList.setFixedCellSize(40);
    setupStockListCellFactory(worstPerformingStockList);
    VBox worstBox = new VBox(10);
    HBox worstHeader = createListHeader();
    worstBox.getChildren().addAll(worst, worstHeader, worstPerformingStockList);

    HBox performanceBox = new HBox(20);
    performanceBox.getChildren().addAll(bestBox, worstBox);

    bestPerformingStockList.prefWidthProperty()
            .bind(performanceBox.widthProperty().divide(2).subtract(10));

    worstPerformingStockList.prefWidthProperty()
            .bind(performanceBox.widthProperty().divide(2).subtract(10));


    searchField = new TextField();
    searchField.setPromptText("search for stocks");
    searchField.getStyleClass().add("input-field");
    searchField.textProperty().addListener((observable, oldValue, newValue) -> {
      updateStockList();
    });

    filtering = new ComboBox<>();
    filtering.setPromptText("Filter stocks");
    filtering.getItems().addAll("Alphabetical", "Highest price", "Lowest price");
    filtering.setOnAction(event -> updateStockList());
    filtering.setValue("Alphabetical");

    stockList = new ListView<>();
    stockList.setFixedCellSize(40);
    setupStockListCellFactory(stockList);
    stockList.setMaxWidth(Double.MAX_VALUE);
    VBox.setVgrow(stockList, Priority.ALWAYS);
    stockList.getItems().setAll(exchange.getAllStocks());

    HBox mainHeader = createListHeader();

    Button nextWeekBtn = new Button("Next Week");
    nextWeekBtn.setOnAction(e -> controller.nextWeek());

    Button endGameBtn = new Button("End Game");
    endGameBtn.setOnAction(e -> {
      Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
      alert.setTitle("End game");
      alert.setHeaderText("Are you sure you want to end the game?");
      alert.setContentText("All shares will be sold at the current market price and the game will end");
      Optional<ButtonType> result = alert.showAndWait();

      if (result.isPresent() && result.get() == ButtonType.OK) {
        controller.sellAllShares();
        app.switchToGameOverView(player, exchange);
      }
    });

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

  private void registerObservers() {
    player.addObserver(this);
    exchange.addObserver(this);
  }

  private void showStockOverlay(Stock stock) {
    overlayPane.getChildren().clear();
    StockView stockView = new StockView();
    stockView.setMaxWidth(600);
    stockView.setMaxHeight(600);
    stockView.getStyleClass().add("stock-view");
    new StockController(stockView, stock, player, exchange, controller, app);
    stockView.getBackBtn().setOnAction(event -> {
      overlayPane.setVisible(false);
    });
    overlayPane.getChildren().add(stockView);
    overlayPane.setVisible(true);
  }

  private void setupStockListCellFactory(ListView<Stock> listView) {
    listView.setCellFactory(view -> new javafx.scene.control.ListCell<>() {
      private final Button seeMoreBtn = new Button("See More");

      @Override
      protected void updateItem(Stock stock, boolean empty) {
        super.updateItem(stock, empty);
        if (empty || stock == null) {
          setText(null);
          setGraphic(null);
        } else {
          seeMoreBtn.setOnAction(event -> {
            showStockOverlay(stock);
          });

          HBox cellBox = new HBox();
          cellBox.setAlignment(Pos.CENTER_LEFT);

          Label symbolLabel = new Label(stock.getSymbol());
          Label companyLabel = new Label(stock.getCompany());
          Label priceLabel = new Label("$" + stock.getSalesPrice());

          String changeText;
          if (stock.getLatestPriceChange().compareTo(BigDecimal.ZERO) > 0) {
            changeText = "+ " + stock.getLatestPriceChange() + "%";
          } else if (stock.getLatestPriceChange().compareTo(BigDecimal.ZERO) < 0) {
            changeText = " " + stock.getLatestPriceChange() + "%";
          } else {
            changeText = "0.00%";
          }

          Label changeTextLabel = new Label(changeText);

          symbolLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.20));
          companyLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.30));
          priceLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.20));
          changeTextLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.20));

          Region spacer = new Region();
          HBox.setHgrow(spacer, Priority.ALWAYS);


          cellBox.getChildren().addAll(
                  symbolLabel,
                  companyLabel,
                  priceLabel,
                  changeTextLabel,
                  spacer,
                  seeMoreBtn);

          setGraphic(cellBox);
          setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        }
      }
    });
  }

  private HBox createListHeader() {
    HBox listHeader = new HBox();
    listHeader.setAlignment(Pos.CENTER_LEFT);

    Label symbolHeader = new Label("Symbol");
    Label companyHeader = new Label("Company");
    Label priceHeader = new Label("Stock price");
    Label changeHeader = new Label("Price change");
    Label seeMoreHeader = new Label("See stock info");

    symbolHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.20));
    companyHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.30));
    priceHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.20));
    changeHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.20));

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    listHeader.getChildren().addAll(
            symbolHeader,
            companyHeader,
            priceHeader,
            changeHeader,
            spacer,
            seeMoreHeader
    );

    return listHeader;
  }

  private void updateStockList() {
    String searchText = searchField.getText();
    List<Stock> stocks;
    if (searchText == null || searchText.isEmpty()) {
      stocks = exchange.getAllStocks();
    } else {
      stocks = exchange.findStocks(searchText);
    }

    if (filtering.getValue().equals("Alphabetical")) {
      stocks.sort((stock1, stock2) -> stock1.getSymbol().compareTo(stock2.getSymbol()));
    } else if (filtering.getValue().equals("Highest price")) {
      stocks.sort((stock1, stock2) -> stock2.getSalesPrice().compareTo(stock1.getSalesPrice()));
    } else if (filtering.getValue().equals("Lowest price")) {
      stocks.sort((stock1, stock2) -> stock1.getSalesPrice().compareTo(stock2.getSalesPrice()));
    }

    stockList.getItems().setAll(stocks);
  }

  @Override
  public void update() {
    moneyLabel.setText("Money: $" + player.getMoney().setScale(2, RoundingMode.DOWN));
    weekLabel.setText("Week: " + exchange.getWeek());
    updateStockList();
    bestPerformingStockList.getItems().setAll(exchange.getGainers(10));
    worstPerformingStockList.getItems().setAll(exchange.getLosers(10));
  }
}
