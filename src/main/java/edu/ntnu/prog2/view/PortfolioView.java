package edu.ntnu.prog2.view;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.controller.GameController;
import edu.ntnu.prog2.controller.SellStockController;
import edu.ntnu.prog2.controller.StockController;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.service.Exchange;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PortfolioView extends StackPane {
  private final GameController controller;
  private final Player player;
  private final Exchange exchange;
  private final App app;
  private final ListView<Share> portfolioList;
  private Label moneyLabel;
  private Label weekLabel;
  private Label netWorthLabel;
  private Button sellBtn;
  private Button backBtn;
  private TextField sellQuantityField;
  private final Button exchangeBtn;
  private final Button transactionBtn;
  private final Button portfolioBtn;
  private StackPane overlayPane;

  public  PortfolioView(App app, GameController controller, Player player, Exchange exchange) {
    this.app = app;
    this.controller = controller;
    this.player = player;
    this.exchange = exchange;

    VBox contentBox = new VBox(10);
    contentBox.setPadding(new Insets(30));

    exchangeBtn =  new Button(" Stock Exchange");
    transactionBtn =  new Button(" Stock Transaction");
    portfolioBtn =  new Button(" Stock Portfolio");

    HBox topMenu = new HBox(20);

    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn);

    moneyLabel = new Label();
    netWorthLabel = new Label();
    weekLabel = new Label();

    portfolioList = new ListView<>();
    portfolioList.setPrefHeight(300);
    portfolioList.setPrefWidth(500);
    setupPortfolioListCellFactory(portfolioList);

    HBox listHeader = new HBox();
    listHeader.setAlignment(Pos.CENTER_LEFT);
    listHeader.setMaxWidth(Double.MAX_VALUE);

    Label stockHeader = new Label("Stock");
    Label quantityHeader = new Label("Quantity");
    Label buyHeader = new Label("Buy price");
    Label currentHeader = new Label("Current price");
    Label seeMoreHeader = new Label("See stock info");

    stockHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.20));
    quantityHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.20));
    buyHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.20));
    currentHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.20));

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    listHeader.getChildren().addAll(
            stockHeader,
            quantityHeader,
            buyHeader,
            currentHeader,
            spacer,
            seeMoreHeader
    );

    VBox centerBox = new VBox(20);
    centerBox.getChildren().addAll(
            moneyLabel,
            netWorthLabel,
            weekLabel,
            listHeader,
            portfolioList
    );

    contentBox.getChildren().addAll(topMenu, centerBox);

    overlayPane = new StackPane();
    overlayPane.setVisible(false);
    overlayPane.getStyleClass().add("overlay-pane");

    getChildren().addAll(contentBox, overlayPane);
  }

  public ListView<Share> getPortfolioList() {
    return portfolioList;
  }

  public Label getMoneyLabel() {
    return moneyLabel;
  }

  public Label getNetWorthLabel() {
    return netWorthLabel;
  }

  public Label getWeekLabel() {
    return weekLabel;
  }

  public TextField getSellQuantityField() {
    return sellQuantityField;
  }

  public Button getSellBtn() {
    return sellBtn;
  }

  public Button getExchangeBtn() {
    return exchangeBtn;
  }

  public Button getTransactionBtn() {
    return transactionBtn;
  }

  public Button getPortfolioBtn() {
    return portfolioBtn;
  }

  private void showShareOverlay(Share share) {
    overlayPane.getChildren().clear();
    SellStockView sellView = new SellStockView();
    sellView.setMaxWidth(600);
    sellView.setMaxHeight(600);
    sellView.getStyleClass().add("stock-view");
    sellView.setShareInfo(share);
    new SellStockController(sellView, share, player, exchange, controller, app);
    sellView.getBackBtn().setOnAction(event -> {
      overlayPane.setVisible(false);
    });
    overlayPane.getChildren().add(sellView);
    overlayPane.setVisible(true);

  }

  private void setupPortfolioListCellFactory(ListView<Share> listView) {
    listView.setCellFactory(view -> new javafx.scene.control.ListCell<>() {
      private final Button seeMoreBtn = new Button("See More");

      @Override
      protected void updateItem(Share share, boolean empty) {

        super.updateItem(share, empty);
        if (empty || share == null) {
          setText(null);
          setGraphic(null);
          return;
        } else {
          seeMoreBtn.setOnAction(event -> {
            showShareOverlay(share);
          });
        }
          HBox cellBox = new HBox();
          cellBox.setAlignment(Pos.CENTER_LEFT);
          cellBox.setMaxWidth(Double.MAX_VALUE);

          Label symbolLabel = new Label(share.getStock().getSymbol());
          Label quantityLabel = new Label(share.getQuantity().toString());
          Label buyPriceLabel = new Label("$" + share.getPurchasePrice());
          Label currentPriceLabel = new Label("$" + share.getStock().getSalesPrice());

          symbolLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.20));
          quantityLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.20));
          buyPriceLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.20));
          currentPriceLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.20));

          Region spacer = new Region();
          HBox.setHgrow(spacer, Priority.ALWAYS);

          cellBox.getChildren().addAll(
                  symbolLabel,
                  quantityLabel,
                  buyPriceLabel,
                  currentPriceLabel,
                  spacer,
                  seeMoreBtn
          );

          setGraphic(cellBox);
          setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        }
    });
  }
}
