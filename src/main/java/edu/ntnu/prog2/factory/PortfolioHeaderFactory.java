package edu.ntnu.prog2.factory;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public final class PortfolioHeaderFactory {

  private static final double STOCK_WIDTH = 0.20;
  private static final double QUANTITY_WIDTH = 0.20;
  private static final double BUY_WIDTH = 0.20;
  private static final double CURRENT_WIDTH = 0.20;

  private PortfolioHeaderFactory() {}

  public static HBox createHeader() {

    HBox header = new HBox();

    Label stock = new Label("Stock");
    Label quantity = new Label("Quantity");
    Label buy = new Label("Buy price");
    Label current = new Label("Current price");
    Label info = new Label("See stock info");

    stock.prefWidthProperty().bind(header.widthProperty().multiply(STOCK_WIDTH));
    quantity.prefWidthProperty().bind(header.widthProperty().multiply(QUANTITY_WIDTH));
    buy.prefWidthProperty().bind(header.widthProperty().multiply(BUY_WIDTH));
    current.prefWidthProperty().bind(header.widthProperty().multiply(CURRENT_WIDTH));

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    header.getChildren().addAll(
            stock,
            quantity,
            buy,
            current,
            spacer,
            info
    );

    return header;
  }
}