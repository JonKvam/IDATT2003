package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.ReceiptData;
import edu.ntnu.prog2.model.Share;

import java.math.BigDecimal;

public final class ReceiptFactory {

  private ReceiptFactory() {
  }

  public static ReceiptData createPurchaseReceipt(
          Share share,
          int week,
          BigDecimal commission,
          BigDecimal totalCost
  ) {

    return new ReceiptData(
            "Purchase",
            week,
            share.getQuantity(),
            share.getStock().getSymbol(),
            share.getStock().getSalesPrice(),
            commission,
            totalCost,
            null
    );
  }

  public static ReceiptData createSaleReceipt(
          Share share,
          int week,
          BigDecimal commission,
          BigDecimal totalValue,
          BigDecimal profit
  ) {

    return new ReceiptData(
            "Sale",
            week,
            share.getQuantity(),
            share.getStock().getSymbol(),
            share.getStock().getSalesPrice(),
            commission,
            totalValue,
            profit
    );
  }
}
