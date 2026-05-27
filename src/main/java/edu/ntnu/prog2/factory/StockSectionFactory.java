package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.Stock;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

/**
 * Factory class for creating stock list sections.
 *
 * <p>A stock section consists of a title, a heading and a listview</p>
 *
 * @author Nicolai
 */
public final class StockSectionFactory {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private StockSectionFactory() {
  }

  /**
   * Creates a stock section containing a heading, a stock header and provides a stock list.
   *
   * @param title the title displayed above the stock list
   * @param listView the list view containing stocks
   * @return a VBox containing the complete stock section
   */
  public static VBox createSection(String title, ListView<Stock> listView) {
    Label heading = new Label(title);
    heading.getStyleClass().add("p");
    listView.setFixedCellSize(40);
    VBox section = new VBox(10);
    section.getChildren()
            .addAll(heading,
            HeaderFactory.createHeaderWithSpacer(
                    new String[] {
                        "Symbol",
                        "Company",
                        "Stock price",
                        "Price change"
                    },
                    new double[] {0.15, 0.30, 0.20, 0.20},
                    "See stock info"),
            listView
    );
    return section;
  }
}