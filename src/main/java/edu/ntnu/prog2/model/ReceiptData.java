package edu.ntnu.prog2.model;

import java.math.BigDecimal;

/**
 * Represents the data shown in the transaction receipt.
 *
 * <p>This class stores information about  a completed stock transaction
 * including: type, week, symbol, quantity, price, commission, value and profit</p>
 *
 * @author Nicolai
 */
public record ReceiptData(
        String transactionType,
        int week,
        BigDecimal quantity,
        String stock,
        BigDecimal price,
        BigDecimal commission,
        BigDecimal total,
        BigDecimal profit
) {
}