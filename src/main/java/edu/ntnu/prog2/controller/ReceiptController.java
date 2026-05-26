package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.model.ReceiptData;
import edu.ntnu.prog2.view.ReceiptView;

public class ReceiptController {

  public ReceiptController(ReceiptView view, ReceiptData data) {

    view.getTransactionTypeLabel().setText("Transaction: " + data.getTransactionType());
    view.getWeekLabel().setText("Week: " + data.getWeek());
    view.getQuantityLabel().setText("Quantity: " + data.getQuantity());
    view.getStockLabel().setText("Stock: " + data.getStock());
    view.getPriceLabel().setText("Price: $" + data.getPrice());
    view.getCommissionLabel().setText("Commission: $" + data.getCommission());

    view.getTotalLabel().setText(
            (data.getTransactionType().equals("Sale")
                    ? "Total value: $"
                    : "Total cost: $")
                    + data.getTotal()
    );

    if (data.getProfit() != null) {
      view.getProfitLabel().setText("Profit: $" + data.getProfit());
    } else {
      view.getProfitLabel().setVisible(false);
      view.getProfitLabel().setManaged(false);
    }
  }
}