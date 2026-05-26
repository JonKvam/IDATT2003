package edu.ntnu.prog2.factory;

import edu.ntnu.prog2.model.ReceiptData;
import edu.ntnu.prog2.model.Share;
import java.math.BigDecimal;

/**
 * Factory class for creating a receipt.
 *
 * <p>This class provides static factory methods for creating
 * receipt data instances for purchase and sale transactions.</p>
 *
 * @author Nicolai
 */
public final class ReceiptFactory {

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private ReceiptFactory() {
  }

  /**
   * Creates receipt data for a stock purchase.
   *
   * @param share the purchased share
   * @param week the week of the purchase
   * @param commission the commission for the purchase
   * @param totalCost the total cost of the purchase
   * @return a receipt containing information about the purchase
   */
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

  /**
   * Creates recept data for a stock purchase.
   *
   * @param share the sold share
   * @param week the week of the sale
   * @param commission the commission of the sale
   * @param totalValue the total value of the sale
   * @param profit the profit earned on the transaction
   * @return a receipt object containing sale information
   */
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
