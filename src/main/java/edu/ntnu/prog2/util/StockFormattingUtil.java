package edu.ntnu.prog2.util;

import java.math.BigDecimal;

/**
 * Utility class for formatting stock related values.
 *
 * <p>Provides helper methods for presenting stock information in a
 * user-friendly format</p>
 *
 * @author Nicolai
 */
public class StockFormattingUtil {

  /**
   * Private constructor to prevent instantiation of utility class.
   */
  private StockFormattingUtil() {}

  /**
   * Formats a stock price change as a percentage string.
   *
   * @param change the percentage change in the stock price
   * @return the formatted percentage string
   */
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
