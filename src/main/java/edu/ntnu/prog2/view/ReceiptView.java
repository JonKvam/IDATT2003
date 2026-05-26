package edu.ntnu.prog2.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * View responsible for displaying transaction receipts.
 *
 * <p>This view presents information about completed stock transaction,
 * including transaction type, week, quantity, symbol, price,
 * commission, total value or cost, and profit if it is a sale</p>
 *
 * @author Nicolai
 */
public class ReceiptView extends VBox {
  private final Label transactionTypeLabel;
  private final Label quantityLabel;
  private final Label weekLabel;
  private final Label stockLabel;
  private final Label priceLabel;
  private final Label commissionLabel;
  private final Label totalLabel;
  private final Label profitLabel;
  private final Button closeBtn;

  /**
   * Constructs a new ReceiptView and initializes all user interface components.
   */
  public ReceiptView() {
    setSpacing(10);
    setPadding(new Insets(30));
    setAlignment(Pos.CENTER);

    getStyleClass().add("stock-view");

    Label headerLabel = new Label("Receipt");
    headerLabel.getStyleClass().add("h1");

    transactionTypeLabel = new Label();
    transactionTypeLabel.getStyleClass().add("medium-text");

    weekLabel = new Label();
    weekLabel.getStyleClass().add("medium-text");

    quantityLabel = new Label();
    quantityLabel.getStyleClass().add("medium-text");

    stockLabel = new Label();
    stockLabel.getStyleClass().add("medium-text");

    priceLabel = new Label();
    priceLabel.getStyleClass().add("medium-text");

    commissionLabel = new Label();
    commissionLabel.getStyleClass().add("medium-text");

    totalLabel = new Label();
    totalLabel.getStyleClass().add("medium-text");

    profitLabel = new Label();
    profitLabel.getStyleClass().add("medium-text");

    closeBtn = new Button("Close");
    closeBtn.getStyleClass().add("light-button");

    getChildren().addAll(
            headerLabel,
            transactionTypeLabel,
            weekLabel,
            quantityLabel,
            stockLabel,
            priceLabel,
            commissionLabel,
            totalLabel,
            profitLabel,
            closeBtn
    );
  }

  public Label getTransactionTypeLabel() {
    return transactionTypeLabel;
  }

  public Label getWeekLabel() {
    return weekLabel;
  }

  public Label getQuantityLabel() {
    return quantityLabel;
  }

  public Label getStockLabel() {
    return stockLabel;
  }

  public Label getPriceLabel() {
    return priceLabel;
  }

  public Label getCommissionLabel() {
    return commissionLabel;
  }

  public Label getTotalLabel() {
    return totalLabel;
  }

  public Label getProfitLabel() {
    return profitLabel;
  }

  public Button getCloseBtn() {
    return closeBtn;
  }
}