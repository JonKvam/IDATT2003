package edu.ntnu.prog2.view;

import edu.ntnu.prog2.factory.HeaderFactory;
import edu.ntnu.prog2.factory.StockListFactory;
import edu.ntnu.prog2.factory.StockSectionFactory;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.observer.Observer;
import edu.ntnu.prog2.service.Exchange;
import java.math.RoundingMode;
import java.util.function.Consumer;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * Main view displaying the stock exchange and player information.
 *
 * <p>This view presents all available stocks, best and worst performing stocks
 * the players current balance and the current week.
 * it also provides controls for searching and filtering stocks,
 * progressing to the next week and viewing transactions and portfolio holdings</p>
 *
 * @author Nicolai
 */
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
  private Button transactionBtn;
  private Button portfolioBtn;
  private Button infoBtn;

  /**
   * Creates a MainView.
   *
   * @param player the player whose information is displayed
   * @param exchange the stock exchange providing stock data
   */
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

    Button exchangeBtn = new Button(" Stock Exchange");
    exchangeBtn.getStyleClass().add("button-big");

    transactionBtn =  new Button("Transaction");
    transactionBtn.getStyleClass().add("button-big");

    portfolioBtn =  new Button("Portfolio");
    portfolioBtn.getStyleClass().add("button-big");

    infoBtn = new Button("Info");
    infoBtn.getStyleClass().add("button-big");

    HBox topMenu = new HBox(20);
    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn, infoBtn);

    Label headerLabel = new Label("Stock Exchange");
    headerLabel.getStyleClass().add("h1");

    moneyLabel = new Label();
    moneyLabel.getStyleClass().add("p");

    weekLabel = new Label();
    weekLabel.getStyleClass().add("p");

    searchField = new TextField();
    searchField.setPromptText("search for stocks");
    searchField.getStyleClass().add("input-field");

    filtering = new ComboBox<>();
    filtering.setPromptText("Filter stocks");
    filtering.getItems().addAll("Alphabetical", "Highest price", "Lowest price");
    filtering.setValue("Alphabetical");
    filtering.getStyleClass().add("filter-combo-box");

    HBox searchFilteringBox = new HBox(20);
    searchFilteringBox.getChildren().addAll(searchField, filtering);

    stockList = new ListView<>();
    stockList.setFixedCellSize(40);
    stockList.setMaxWidth(Double.MAX_VALUE);
    VBox.setVgrow(stockList, Priority.ALWAYS);
    stockList.getItems().setAll(exchange.getAllStocks());

    HBox mainHeader = HeaderFactory.createHeaderWithSpacer(
            new String[] {
                "Symbol",
                "Company",
                "Stock price",
                "Price change"
            },
            new double[] {0.15, 0.30, 0.20, 0.20},
            "See stock info"
    );
    mainHeader.getStyleClass().add("p");

    bestPerformingStockList = new ListView<>();
    VBox bestBox = StockSectionFactory.createSection(
            "Best Performing Stocks", bestPerformingStockList
    );

    worstPerformingStockList = new ListView<>();
    VBox worstBox = StockSectionFactory.createSection(
            "Worst Performing Stocks", worstPerformingStockList
    );

    HBox performanceBox = new HBox(20);
    performanceBox.getChildren().addAll(bestBox, worstBox);

    bestPerformingStockList.prefWidthProperty()
            .bind(performanceBox.widthProperty().divide(2).subtract(10));

    worstPerformingStockList.prefWidthProperty()
            .bind(performanceBox.widthProperty().divide(2).subtract(10));

    nextWeekBtn = new Button("Next Week ->");
    nextWeekBtn.getStyleClass().add("button-big");

    endGameBtn = new Button("End Game");
    endGameBtn.getStyleClass().add("button-big");

    HBox bottomBox = new HBox(20);

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    bottomBox.getChildren().addAll(nextWeekBtn, spacer, endGameBtn);

    contentBox.getChildren().addAll(
            topMenu,
            headerLabel,
            moneyLabel,
            weekLabel,
            searchFilteringBox,
            mainHeader,
            stockList,
            performanceBox,
            bottomBox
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

  public Button getInfoBtn() {
    return infoBtn;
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

  /**
   * Sets the cell factory used for all stocks listed in the view.
   *
   * @param action action to perform when a stock is selected
   */
  public void setStockCellFactory(Consumer<Stock> action) {
    stockList.setCellFactory(StockListFactory.createStockCellFactory(action));
    bestPerformingStockList.setCellFactory(StockListFactory.createStockCellFactory(action));
    worstPerformingStockList.setCellFactory(StockListFactory.createStockCellFactory(action));
  }

  /**
   * Displays a stock information overlay.
   *
   * @param stockView the stock view to display
   */
  public void showOverlay(StockView stockView) {
    overlayPane.getChildren().clear();
    stockView.setMaxWidth(800);
    stockView.setMaxHeight(700);
    overlayPane.getChildren().add(stockView);
    overlayPane.setVisible(true);
    stockView.getBackBtn().setOnAction(event -> overlayPane.setVisible(false));
  }

  /**
   * Displays a transaction receipt overlay.
   *
   * @param receiptView the receipt view to display
   */
  public void showReceiptOverlay(ReceiptView receiptView) {
    overlayPane.getChildren().clear();
    receiptView.setMaxWidth(500);
    receiptView.setMaxHeight(500);
    overlayPane.getChildren().add(receiptView);
    overlayPane.setVisible(true);
    receiptView.getCloseBtn().setOnAction(event -> overlayPane.setVisible(false));
  }

  /**
   * Displays an information overlay containing game instruction.
   *
   * @param infoView the information view to display
   */
  public void showInfoOverlay(InfoView infoView) {
    overlayPane.getChildren().clear();
    infoView.setMaxWidth(600);
    infoView.setMaxHeight(500);
    overlayPane.getChildren().add(infoView);
    overlayPane.setVisible(true);
    infoView.getCloseBtn().setOnAction(event -> overlayPane.setVisible(false));
  }

  @Override
  public void update() {
    moneyLabel.setText("Money: $" + player.getMoney().setScale(2, RoundingMode.DOWN));
    weekLabel.setText("Week: " + exchange.getWeek());
    bestPerformingStockList.getItems().setAll(exchange.getGainers(10));
    worstPerformingStockList.getItems().setAll(exchange.getLosers(10));
  }
}
