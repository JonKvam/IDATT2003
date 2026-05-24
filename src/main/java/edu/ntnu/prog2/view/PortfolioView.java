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

    HBox listHeader = new HBox(20);
    listHeader.setAlignment(Pos.CENTER_LEFT);

    Label stockHeader = new Label("Stock");
    stockHeader.setPrefWidth(350);

    Label quantityHeader = new Label("Quantity");
    quantityHeader.setPrefWidth(350);

    Label buyHeader = new Label("Buy price");
    buyHeader.setPrefWidth(350);

    Label currentHeader = new Label("Current price");
    currentHeader.setPrefWidth(350);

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
          HBox cellBox = new HBox(20);
          cellBox.setAlignment(Pos.CENTER_LEFT);

          Label symbolLabel = new Label(share.getStock().getSymbol());
          symbolLabel.setAlignment(Pos.CENTER_LEFT);
          symbolLabel.setPrefWidth(350);

          Label quantityLabel = new Label(share.getQuantity().toString());
          quantityLabel.setAlignment(Pos.CENTER_LEFT);
          quantityLabel.setPrefWidth(350);

          Label buyPriceLabel = new Label("$" + share.getPurchasePrice());
          buyPriceLabel.setAlignment(Pos.CENTER_LEFT);
          buyPriceLabel.setPrefWidth(350);

          Label currentPriceLabel = new Label("$" + share.getStock().getSalesPrice());
          currentPriceLabel.setAlignment(Pos.CENTER_LEFT);
          currentPriceLabel.setPrefWidth(320);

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
