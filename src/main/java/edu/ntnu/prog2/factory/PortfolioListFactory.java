package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.Share;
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
 * Factory class for creating portfolio list cells.
 *
 * <p>This factory creates custom list cells used by a
 * list view to display shares in a players portfolio</p>
 *
 * @author Nicolai
 */
public final class PortfolioListFactory {

  private static final double WIDTH = 0.20;

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private PortfolioListFactory() {}

  /**
   * Creates a cell factory for displaying shares in a portfolio list.
   *
   * @param action the action to perform when the see more button is pressed
   * @return a callback that creates custom share cells
   */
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

      stock.prefWidthProperty().bind(row.widthProperty().multiply(WIDTH));
      quantity.prefWidthProperty().bind(row.widthProperty().multiply(WIDTH));
      buy.prefWidthProperty().bind(row.widthProperty().multiply(WIDTH));
      current.prefWidthProperty().bind(row.widthProperty().multiply(WIDTH));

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