package edu.ntnu.prog2.io;

import edu.ntnu.prog2.model.Stock;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Utility class for writing stock data to a csv file.
 *
 * <p>The class provides functionality for exporting a collection of
 * stock objects to a file</p>
 *
 * @author Nicolai
 */
public class StockFileWriter {

  /**
   * Writes a list of stocks to a csv file.
   *
   * @param filePath the path of the file to write to
   * @param stocks the list of stocks to write
   * @throws IOException if an error occurs while writing to the file
   */
  public static void writeStocksToFile(String filePath, List<Stock> stocks) throws IOException {
    try (FileWriter writer = new FileWriter(filePath)) {
      for (Stock stock : stocks) {
        writer.write(stock.getSymbol()
                + ","
                + stock.getCompany()
                + ","
                + stock.getSalesPrice()
                + "\n"
        );
      }
    }
  }
}
