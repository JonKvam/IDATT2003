package edu.ntnu.prog2.factory;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

/**
 * Factory class for creating quantity control components.
 *
 * <p>This factory creates a horizontal layout containing
 * controls for adjusting a quantity value</p>
 *
 * @author Nicolai
 */
public final class QuantityControlFactory {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private QuantityControlFactory() {}

  /**
   * Creates a quantity control box containing the provided buttons and text field.
   *
   * @param minBtn button for minimum value
   * @param decreaseBtn button to decrease the value
   * @param field thext field displaying the current quantity
   * @param increaseBtn button to increase the value
   * @param maxBtn button for maximum value
   * @return an HBox containing the quantity controls
   */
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