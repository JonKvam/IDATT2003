package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.model.ReceiptData;
import edu.ntnu.prog2.view.ReceiptView;

/**
 * Controller responsible for handling the receipt view.
 *
 * <p>This controller gives the {@link ReceiptView} information
 * about the purchase or the sale and managing navigation</p>
 */
public class ReceiptController {

  /**
   * Constructor for ReceiptController.
   *
   * @param view the ReceiptView
   * @param data the data related to the transaction
   */
  public ReceiptController(ReceiptView view, ReceiptData data) {

    view.getTransactionTypeLabel().setText("Transaction: " + data.transactionType());
    view.getWeekLabel().setText("Week: " + data.week());
    view.getQuantityLabel().setText("Quantity: " + data.quantity());
    view.getStockLabel().setText("Stock: " + data.stock());
    view.getPriceLabel().setText("Price: $" + data.price());
    view.getCommissionLabel().setText("Commission: $" + data.commission());

    view.getTotalLabel().setText(
            (data.transactionType().equals("Sale")
                    ? "Total value: $"
                    : "Total cost: $")
                    + data.total()
    );

    if (data.profit() != null) {
      view.getProfitLabel().setText("Profit: $" + data.profit());
    } else {
      view.getProfitLabel().setVisible(false);
      view.getProfitLabel().setManaged(false);
    }
  }
}