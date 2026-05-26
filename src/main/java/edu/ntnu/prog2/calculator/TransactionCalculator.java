package edu.ntnu.prog2.calculator;

import java.math.BigDecimal;

/**
 * Defines methods for calculating values related to a transaction.
 *
 * <p>This interface is responsible for calculating the gross
 * transaction value, commission fee, taxes, and the total amount</p>
 *
 * @author Nicolai
 */
public interface TransactionCalculator {
  /**
   * Calculates the gross value of a transaction.
   *
   * @return the gross value of a transaction
   */
  BigDecimal calculateGross();

  /**
   * Calculates the commission value of a transaction.
   *
   * @return the commission value
   */
  BigDecimal calculateCommission();

  /**
   * Calculate the tax value of a transaction.
   *
   * @return the tax value
   */
  BigDecimal calculateTax();

  /**
   * Calculate the total value of a transaction.
   *
   * @return the total value
   */
  BigDecimal calculateTotal();
}
