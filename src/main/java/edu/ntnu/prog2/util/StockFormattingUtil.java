package edu.ntnu.prog2.util;

import java.math.BigDecimal;

public class StockFormattingUtil {
  private StockFormattingUtil() {}

  public static String formatPriceChange(BigDecimal change) {
    if (change.compareTo(BigDecimal.ZERO) > 0) {
      return "+" + change + "%";
    }
    if (change.compareTo(BigDecimal.ZERO) < 0) {
      return change + "%";
    }

    return "0.00%";
  }
}
