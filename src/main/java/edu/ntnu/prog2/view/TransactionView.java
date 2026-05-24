package edu.ntnu.prog2.view;

import edu.ntnu.prog2.model.Transaction;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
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
    setupTransactionCellFactory();

    getChildren().addAll(topMenu, moneyLabel, netWorthLabel, weekLabel, transactionList);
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

  private void setupTransactionCellFactory() {
    transactionList.setCellFactory(list -> new ListCell<>() {

      @Override
      protected void updateItem(Transaction transaction, boolean empty) {
        super.updateItem(transaction, empty);

        if (empty || transaction == null) {
          setGraphic(null);
          return;
        }

        HBox row = new HBox(20);

        Label week = new Label("Week: " + transaction.getWeek());
        Label stock = new Label("Stock: " + transaction.getShare().getStock().getSymbol());
        Label quantity = new Label("Quantity: " + transaction.getShare().getQuantity().toString());
        Label value = new Label("$ " + transaction.getCalculator().calculateTotal());

        row.getChildren().addAll(week, stock, quantity, value);

        setGraphic(row);
      }
    });
  }
}
