package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.util.StockFormattingUtil;
import java.util.function.Consumer;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.util.Callback;

/**
 * Factory class for creating custom listview cells for stocks.
 *
 * <p>This factory creates a cell factory used to display
 * stock objects in a listview.</p>
 *
 * @author Nicolai
 */
public final class StockListFactory {

  private static final double SYMBOL_WIDTH = 0.15;
  private static final double COMPANY_WIDTH = 0.30;
  private static final double PRICE_WIDTH = 0.20;
  private static final double CHANGE_WIDTH = 0.20;

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private StockListFactory() {}

  /**
   * Creates a cell factory for displaying stocks in a listview.
   *
   * @param seeMoreAction action to execute when user presses seemore for a stock
   * @return a cell factory that creates custom stock cells
   */
  public static Callback<ListView<Stock>, ListCell<Stock>> createStockCellFactory(
          Consumer<Stock> seeMoreAction) {
    return list -> new StockCell(seeMoreAction);
  }

  private static class StockCell extends ListCell<Stock> {
    private final Consumer<Stock> seeMoreAction;
    private final Button seeMoreBtn;

    StockCell(Consumer<Stock> seeMoreAction) {
      this.seeMoreAction = seeMoreAction;
      this.seeMoreBtn = new Button("See more");
    }

    @Override
    protected void updateItem(Stock stock, boolean empty) {
      super.updateItem(stock, empty);
      if (empty || stock == null) {
        setText(null);
        setGraphic(null);
        return;
      }

      seeMoreBtn.setOnAction(e -> seeMoreAction.accept(stock));
      seeMoreBtn.getStyleClass().add("dark-button");

      HBox cellBox = new HBox();
      cellBox.setAlignment(Pos.CENTER_LEFT);

      Label symbolLabel = new Label(stock.getSymbol());
      Label companyLabel = new Label(stock.getCompany());
      Label priceLabel = new Label("$" + stock.getSalesPrice());

      Label changeLabel = new Label(
              StockFormattingUtil.formatPriceChange(stock.getLatestPriceChange())
      );

      symbolLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(SYMBOL_WIDTH));
      companyLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(COMPANY_WIDTH));
      priceLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(PRICE_WIDTH));
      changeLabel.prefWidthProperty().bind(cellBox.widthProperty().multiply(CHANGE_WIDTH));

      Region spacer = new Region();
      HBox.setHgrow(spacer, Priority.ALWAYS);

      cellBox.getChildren().addAll(
              symbolLabel,
              companyLabel,
              priceLabel,
              changeLabel,
              spacer,
              seeMoreBtn
      );

      setGraphic(cellBox);
      setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
    }
  };
}
