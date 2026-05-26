package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.Transaction;
import javafx.geometry.Pos;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.util.Callback;

/**
 * Factory class for creating custom transaction list cells.
 *
 * <p>This factory provides a cell factory for displaying transaction objects
 * in a list view.Each transaction is shown as a row
 * containing information about the transaction</p>
 *
 * @author Nicolai
 */
public final class TransactionListFactory {

  private static final double COLUMN_WIDTH = 0.20;

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private TransactionListFactory() {
  }

  /**
   * Creates a cell factory for displaying transactions in a list view.
   *
   * @return a callback that creates custom transaction cells
   */
  public static Callback<ListView<Transaction>, ListCell<Transaction>> createCellFactory() {
    return list -> new TransactionCell();
  }

  private static class TransactionCell extends ListCell<Transaction> {

    @Override
    protected void updateItem(Transaction transaction, boolean empty
    ) {
      super.updateItem(transaction, empty);

      if (empty || transaction == null) {
        setGraphic(null);
        return;
      }

      HBox row = new HBox();
      row.setAlignment(Pos.CENTER_LEFT);

      Label week = new Label(String.valueOf(transaction.getWeek()));
      Label stock = new Label(transaction.getShare().getStock().getSymbol());
      Label type = new Label(transaction.getTransactionType());
      Label quantity = new Label(transaction.getShare().getQuantity().toString());
      Label value = new Label("$ " + transaction.getCalculator().calculateTotal());

      week.prefWidthProperty().bind(row.widthProperty().multiply(COLUMN_WIDTH));
      stock.prefWidthProperty().bind(row.widthProperty().multiply(COLUMN_WIDTH));
      type.prefWidthProperty().bind(row.widthProperty().multiply(COLUMN_WIDTH));
      quantity.prefWidthProperty().bind(row.widthProperty().multiply(COLUMN_WIDTH));
      value.prefWidthProperty().bind(row.widthProperty().multiply(COLUMN_WIDTH));

      row.getChildren().addAll(
              week,
              stock,
              type,
              quantity,
              value
      );

      setGraphic(row);
      setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
    }
  }
}