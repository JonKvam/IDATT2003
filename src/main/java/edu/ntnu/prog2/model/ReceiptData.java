package edu.ntnu.prog2.model;

import java.math.BigDecimal;

public class ReceiptData {

  private final String transactionType;
  private final int week;
  private final String stock;
  private final BigDecimal quantity;
  private final BigDecimal price;
  private final BigDecimal commission;
  private final BigDecimal total;
  private final BigDecimal profit;

  public ReceiptData(
          String transactionType,
          int week,
          BigDecimal quantity,
          String stock,
          BigDecimal price,
          BigDecimal commission,
          BigDecimal total,
          BigDecimal profit
  ) {
    this.transactionType = transactionType;
    this.week = week;
    this.quantity = quantity;
    this.stock = stock;
    this.price = price;
    this.commission = commission;
    this.total = total;
    this.profit = profit;
  }

  public String getTransactionType() {
    return transactionType;
  }

  public int getWeek() {
    return week;
  }

  public BigDecimal getQuantity() {
    return quantity;
  }

  public String getStock() {
    return stock;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public BigDecimal getCommission() {
    return commission;
  }

  public BigDecimal getTotal() {
    return total;
  }

  public BigDecimal getProfit() {
    return profit;
  }
}