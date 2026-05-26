package edu.ntnu.prog2.factory;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/**
 * Factory class responsible for creating the header used in the transaction view.
 *
 * <p>the header containing labels for the transaction properties:
 * week, symbol, type, quantity, value</p>
 *
 * @author Nicolai
 */
public final class TransactionHeaderFactory {

  private static final double COLUMN_WIDTH = 0.20;

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private TransactionHeaderFactory() {}

  /**
   * Creates and returns a formatted header for the transaction list.
   *
   * @return an HBox containing the transaction list header
   */
  public static HBox createHeader() {

    HBox header = new HBox();

    Label week = new Label("Week");
    week.getStyleClass().add("header-text");

    Label stock = new Label("Stock");
    stock.getStyleClass().add("header-text");

    Label type = new Label("Type");
    type.getStyleClass().add("header-text");

    Label quantity = new Label("Quantity");
    quantity.getStyleClass().add("header-text");

    Label value = new Label("Value");
    value.getStyleClass().add("header-text");

    week.prefWidthProperty().bind(header.widthProperty().multiply(COLUMN_WIDTH));
    stock.prefWidthProperty().bind(header.widthProperty().multiply(COLUMN_WIDTH));
    type.prefWidthProperty().bind(header.widthProperty().multiply(COLUMN_WIDTH));
    quantity.prefWidthProperty().bind(header.widthProperty().multiply(COLUMN_WIDTH));
    value.prefWidthProperty().bind(header.widthProperty().multiply(COLUMN_WIDTH));

    header.getChildren().addAll(
            week,
            stock,
            type,
            quantity,
            value
    );

    return header;
  }
}