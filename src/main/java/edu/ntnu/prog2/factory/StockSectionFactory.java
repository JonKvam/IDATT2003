package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.Stock;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public final class StockSectionFactory {

  private StockSectionFactory() {
  }

  public static VBox createSection(String title, ListView<Stock> listView) {
    Label heading = new Label(title);
    heading.getStyleClass().add("p");
    listView.setFixedCellSize(40);
    VBox section = new VBox(10);
    section.getChildren().addAll(heading, StockHeaderFactory.createHeader(), listView);
    return section;
  }
}