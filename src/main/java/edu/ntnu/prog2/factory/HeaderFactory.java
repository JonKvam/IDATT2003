package edu.ntnu.prog2.factory;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

/**
 * Factory class for creating a header for stock lists.
 *
 * <p>This factory creates a header for a stock list
 * containing the name for the different elements in the list</p>
 *
 * @author Nicolai
 */
public final class HeaderFactory {

  /**
   * Private constructor to prevent instantiation of this class.
   */
  private HeaderFactory() {}

  /**
   * Creates a header for the stock list.
   *
   * @param titles titles of the header
   * @param widths the width of the elements
   * @return a HBox header for the stock list
   */
  public static HBox createHeader(String[] titles, double[] widths) {

    if (titles.length != widths.length) {
      throw new IllegalArgumentException(
              "Titles and widths must have same length");
    }

    HBox header = new HBox();

    for (int i = 0; i < titles.length; i++) {

      Label label = new Label(titles[i]);
      label.getStyleClass().add("header-text");

      label.prefWidthProperty().bind(header.widthProperty().multiply(widths[i]));
      header.getChildren().add(label);
    }

    return header;
  }

  /**
   * Creates a header with a spacer for a stock list.
   *
   * @param titles titles of the header
   * @param widths the width of the elements
   * @param trailingText the trailing text of the header
   * @return a HBox header with a spacer for the stock list
   */
  public static HBox createHeaderWithSpacer(String[] titles, double[] widths, String trailingText) {

    HBox header = createHeader(titles, widths);

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    Label trailing = new Label(trailingText);
    trailing.getStyleClass().add("header-text");

    header.getChildren().addAll(spacer, trailing);

    return header;
  }
}