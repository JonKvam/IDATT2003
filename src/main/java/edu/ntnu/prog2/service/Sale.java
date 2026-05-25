package edu.ntnu.prog2.service;

import edu.ntnu.prog2.calculator.SaleCalculator;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.model.Transaction;

/**
 * Subclass extending Transaction to handle sales.
 *
 * <p>The class commits sales. </p>
 *
 * @author Nicolai
 */
public class Sale extends Transaction {

  /**
   * Constructor for sale.
   *
   * @param share instance of share to be sold
   * @param week the week of which the sale takes place
   */
  public Sale(Share share, int week) {
    super(share, week, new SaleCalculator(share));
  }
  
  /**
   * Validates and commits a sale.
   *
   * @param player player to commit sale
   */
  @Override
  public void commit(Player player) {
    validateCommit(player);
    setCommitted(true);
    player.addMoney(calculator.calculateTotal());
    player.getPortfolio().reduceShareQuantity(getShare(), getShare().getQuantity());
    player.getTransactionArchive().addTransaction(this);
  }

  @Override
  public String getTransactionType() {
    return "Sale";
  }
}
