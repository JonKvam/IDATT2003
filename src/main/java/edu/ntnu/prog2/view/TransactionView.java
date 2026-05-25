package edu.ntnu.prog2.view;

import edu.ntnu.prog2.model.Transaction;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TransactionView extends VBox {
  private final ListView<Transaction> transactionList;
  private final Label moneyLabel;
  private final Label netWorthLabel;
  private final Label weekLabel;
  private final Button exchangeBtn;
  private final Button transactionBtn;
  private final Button portfolioBtn;

  public TransactionView() {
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

    transactionList = new ListView<>();
    transactionList.setPrefHeight(500);
    setupTransactionCellFactory(transactionList);

    HBox listHeader = new HBox();
    listHeader.setAlignment(Pos.CENTER_LEFT);
    listHeader.setMaxWidth(Double.MAX_VALUE);

    Label week = new Label("Week");
    Label stock = new Label("Stock");
    Label quantity = new Label("Quantity");
    Label value = new Label("Value");

    week.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));
    stock.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));
    quantity.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));
    value.prefWidthProperty().bind(listHeader.widthProperty().multiply(0.25));

    listHeader.getChildren().addAll(week, stock, quantity, value);

    getChildren().addAll(topMenu, moneyLabel, netWorthLabel, weekLabel, listHeader, transactionList);
  }

  public ListView<Transaction> getTransactionList() {
    return transactionList;
  }

  public Label getMoneyLabel() {
    return moneyLabel;
  }

  public Label getWeekLabel() {
    return weekLabel;
  }

  public Label getNetWorthLabel() {
    return netWorthLabel;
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

  private void setupTransactionCellFactory(ListView<Transaction> listView) {
    transactionList.setCellFactory(list -> new ListCell<>() {

      @Override
      protected void updateItem(Transaction transaction, boolean empty) {
        super.updateItem(transaction, empty);

        if (empty || transaction == null) {
          setText(null);
          setGraphic(null);
          return;
        }

        HBox cellBox = new HBox();
        cellBox.setAlignment(Pos.CENTER_LEFT);
        cellBox.setMaxWidth(Double.MAX_VALUE);

        Label week = new Label(String.valueOf(transaction.getWeek()));
        Label stock = new Label(transaction.getShare().getStock().getSymbol());
        Label quantity = new Label(transaction.getShare().getQuantity().toString());
        Label value = new Label("$ " + transaction.getCalculator().calculateTotal());

        week.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));
        stock.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));
        quantity.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));
        value.prefWidthProperty().bind(cellBox.widthProperty().multiply(0.25));

        cellBox.getChildren().addAll(week, stock, quantity, value);

        setGraphic(cellBox);
        setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
      }
    });
  }
}
