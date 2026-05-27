package edu.ntnu.prog2.view;

import edu.ntnu.prog2.factory.HeaderFactory;
import edu.ntnu.prog2.factory.TransactionListFactory;
import edu.ntnu.prog2.model.Transaction;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * View responsible for displaying the players transaction history.
 *
 * <p>This view presents information about the players current money,
 * net worth and current week, with a list of completed transactions.</p>
 *
 * @author Nicolai
 */
public class TransactionView extends VBox {
  private final ListView<Transaction> transactionList;
  private final Label moneyLabel;
  private final Label netWorthLabel;
  private final Label weekLabel;
  private final Button exchangeBtn;
  private final Button transactionBtn;
  private final Button portfolioBtn;

  /**
   * Creates a new transaction view and initializes all user interface components.
   */
  public TransactionView() {
    setSpacing(10);
    setPadding(new Insets(30));

    exchangeBtn =  new Button(" Stock Exchange");
    exchangeBtn.getStyleClass().add("button-big");

    transactionBtn =  new Button("Transaction");
    transactionBtn.getStyleClass().add("button-big");

    portfolioBtn =  new Button("Portfolio");
    portfolioBtn.getStyleClass().add("button-big");

    HBox topMenu = new HBox(20);
    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn);

    Label headerLabel = new Label("Transactions");
    headerLabel.getStyleClass().add("h1");

    moneyLabel = new Label();
    moneyLabel.getStyleClass().add("p");

    netWorthLabel = new Label();
    netWorthLabel.getStyleClass().add("p");

    weekLabel = new Label();
    weekLabel.getStyleClass().add("p");

    transactionList = new ListView<>();
    transactionList.setPrefHeight(500);

    HBox listHeader = HeaderFactory.createHeader(
            new String[] {
                "Week",
                "Stock",
                "Type",
                "Quantity",
                "Value"
            },
            new double[] {0.20, 0.20, 0.20, 0.20, 0.20}
    );

    getChildren().addAll(
            topMenu,
            headerLabel,
            moneyLabel,
            netWorthLabel,
            weekLabel,
            listHeader,
            transactionList
    );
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

  /**
   * Initializes the transaction list with a custom cell factory
   * used to display transactions.
   */
  public void initializeTransactionList() {
    transactionList.setCellFactory(
            TransactionListFactory.createCellFactory()
    );
  }
}
