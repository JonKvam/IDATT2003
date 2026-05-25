package edu.ntnu.prog2.factory;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public final class QuantityControlFactory {

  private QuantityControlFactory() {}

  public static HBox createQuantityBox(
          Button minBtn,
          Button decreaseBtn,
          TextField field,
          Button increaseBtn,
          Button maxBtn
  ) {

    HBox box = new HBox(10);
    box.setAlignment(Pos.CENTER);

    box.getChildren().addAll(
            minBtn,
            decreaseBtn,
            field,
            increaseBtn,
            maxBtn
    );

    return box;
  }
}