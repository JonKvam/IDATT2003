package edu.ntnu.prog2.factory;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public final class StockHeaderFactory {

  private static final double SYMBOL_WIDTH = 0.20;
  private static final double COMPANY_WIDTH = 0.30;
  private static final double PRICE_WIDTH = 0.20;
  private static final double CHANGE_WIDTH = 0.20;

  private StockHeaderFactory() {}

  public static HBox createHeader() {

    HBox header = new HBox();

    Label symbol = new Label("Symbol");
    Label company = new Label("Company");
    Label price = new Label("Stock price");
    Label change = new Label("Price change");
    Label info = new Label("See stock info");

    symbol.prefWidthProperty().bind(header.widthProperty().multiply(SYMBOL_WIDTH));
    company.prefWidthProperty().bind(header.widthProperty().multiply(COMPANY_WIDTH));
    price.prefWidthProperty().bind(header.widthProperty().multiply(PRICE_WIDTH));
    change.prefWidthProperty().bind(header.widthProperty().multiply(CHANGE_WIDTH));

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    header.getChildren().addAll(
            symbol,
            company,
            price,
            change,
            spacer,
            info
    );

    return header;
  }
}