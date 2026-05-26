package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.Share;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.Callback;

import java.util.function.Consumer;

public final class PortfolioListFactory {

  private static final double STOCK_WIDTH = 0.20;
  private static final double QUANTITY_WIDTH = 0.20;
  private static final double BUY_WIDTH = 0.20;
  private static final double CURRENT_WIDTH = 0.20;

  private PortfolioListFactory() {}

  public static Callback<ListView<Share>, ListCell<Share>>
  createShareCellFactory(Consumer<Share> action) {

    return list -> new ShareCell(action);
  }

  private static class ShareCell extends ListCell<Share> {

    private final Consumer<Share> action;
    private final Button seeMoreBtn;

    ShareCell(Consumer<Share> action) {
      this.action = action;
      this.seeMoreBtn = new Button("See More");
    }

    @Override
    protected void updateItem(Share share, boolean empty) {

      super.updateItem(share, empty);

      if (empty || share == null) {
        setGraphic(null);
        return;
      }

      seeMoreBtn.setOnAction(e -> action.accept(share));
      seeMoreBtn.getStyleClass().add("dark-button");

      HBox row = new HBox();
      row.setAlignment(Pos.CENTER_LEFT);

      Label stock = new Label(share.getStock().getSymbol());
      Label quantity = new Label(share.getQuantity().toString());
      Label buy = new Label("$" + share.getPurchasePrice());
      Label current = new Label("$" + share.getStock().getSalesPrice());

      stock.prefWidthProperty().bind(row.widthProperty().multiply(STOCK_WIDTH));
      quantity.prefWidthProperty().bind(row.widthProperty().multiply(QUANTITY_WIDTH));
      buy.prefWidthProperty().bind(row.widthProperty().multiply(BUY_WIDTH));
      current.prefWidthProperty().bind(row.widthProperty().multiply(CURRENT_WIDTH));

      Region spacer = new Region();
      HBox.setHgrow(spacer, Priority.ALWAYS);

      row.getChildren().addAll(
              stock,
              quantity,
              buy,
              current,
              spacer,
              seeMoreBtn
      );

      setGraphic(row);
      setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
    }
  }
}