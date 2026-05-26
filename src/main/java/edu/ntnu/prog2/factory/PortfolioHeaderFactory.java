package edu.ntnu.prog2.factory;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

/**
 * Factory class for creating header used in the portfolio.
 *
 * <p>The header contains labels for stock information used in the
 * portfolio view</p>
 *
 * @author Nicolai
 */
public final class PortfolioHeaderFactory {

  private static final double STOCK_WIDTH = 0.20;
  private static final double QUANTITY_WIDTH = 0.20;
  private static final double BUY_WIDTH = 0.20;
  private static final double CURRENT_WIDTH = 0.20;

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private PortfolioHeaderFactory() {}

  /**
   * Creates a header row for the portfolio list.
   *
   * @return a HBox containing the portfolio list header
   */
  public static HBox createHeader() {

    HBox header = new HBox();

    Label stock = new Label("Stock");
    stock.getStyleClass().add("header-text");

    Label quantity = new Label("Quantity");
    quantity.getStyleClass().add("header-text");

    Label buy = new Label("Buy price");
    buy.getStyleClass().add("header-text");

    Label current = new Label("Current price");
    current.getStyleClass().add("header-text");

    Label info = new Label("See stock info");
    info.getStyleClass().add("header-text");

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