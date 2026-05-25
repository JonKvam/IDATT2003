package edu.ntnu.prog2.view;

import edu.ntnu.prog2.model.Share;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PortfolioView extends VBox {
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

  public  PortfolioView() {
    setSpacing(10);
    setPadding(new Insets(30));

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

    sellQuantityField = new TextField();
    sellQuantityField.setPromptText("Enter quantity to sell");

    sellBtn = new Button("Sell selected");

    HBox listHeader = new HBox();
    listHeader.setAlignment(Pos.CENTER_LEFT);
    listHeader.setMaxWidth(Double.MAX_VALUE);

    Label stockHeader = new Label("Stock");
    Label quantityHeader = new Label("Quantity");
    Label buyHeader = new Label("Buy price");
    Label currentHeader = new Label("Current price");

    stockHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));
    quantityHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));
    buyHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));
    currentHeader.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));

    listHeader.getChildren().addAll(stockHeader, quantityHeader, buyHeader, currentHeader);

    VBox centerBox = new VBox(20);
    centerBox.getChildren().addAll(
            moneyLabel,
            netWorthLabel,
            weekLabel,
            listHeader,
            portfolioList,
            sellQuantityField,
            sellBtn
    );

    getChildren().addAll(topMenu, centerBox);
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

  private void setupPortfolioListCellFactory(ListView<Share> listView) {
    listView.setCellFactory(view -> new javafx.scene.control.ListCell<>() {

      @Override
      protected void updateItem(Share share, boolean empty) {
        super.updateItem(share, empty);
        if (empty || share == null) {
          setText(null);
          setGraphic(null);
          return;
        }
          HBox cellBox = new HBox();
          cellBox.setAlignment(Pos.CENTER_LEFT);
          cellBox.setMaxWidth(Double.MAX_VALUE);

          Label symbolLabel = new Label(share.getStock().getSymbol());
          Label quantityLabel = new Label(share.getQuantity().toString());
          Label buyPriceLabel = new Label("$" + share.getPurchasePrice());
          Label currentPriceLabel = new Label("$" + share.getStock().getSalesPrice());

          symbolLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));
          quantityLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));
          buyPriceLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));
          currentPriceLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));

          cellBox.getChildren().addAll(
                  symbolLabel,
                  quantityLabel,
                  buyPriceLabel,
                  currentPriceLabel
          );

          setGraphic(cellBox);
          setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        }
    });
  }
}
