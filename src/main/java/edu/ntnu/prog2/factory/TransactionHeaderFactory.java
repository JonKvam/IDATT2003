package edu.ntnu.prog2.factory;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public final class TransactionHeaderFactory {

  private static final double COLUMN_WIDTH = 0.20;

  private TransactionHeaderFactory() {}

  public static HBox createHeader() {

    HBox header = new HBox();

    Label week = new Label("Week");
    Label stock = new Label("Stock");
    Label type = new Label("Type");
    Label quantity = new Label("Quantity");
    Label value = new Label("Value");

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