package edu.ntnu.prog2.view;

import edu.ntnu.prog2.factory.ChartFactory;
import edu.ntnu.prog2.factory.QuantityControlFactory;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.util.PriceChartUtil;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * View responsible for displaying detailed information about a stock.
 *
 * <p>This view presents information about a selected stock, including
 * company details, current and historical prices, and controls for
 * purchasing shares. It also displays a price history chart.</p>
 *
 * @author Nicolai
 */
public class StockView extends VBox {
  private final Label symbolLabel;
  private final Label companyLabel;
  private final Label currentPriceLabel;
  private final Label highestPriceLabel;
  private final Label lowestPriceLabel;
  private final Label buyStock;
  private final Label totalCostLabel;
  private final Label commissionLabel;
  private final Label remainingMoneyLabel;
  private final LineChart<Number, Number> priceChart;
  private final TextField quantityTextField;
  private final Button buyBtn;
  private final Button backBtn;
  private final Button increaseBtn;
  private final Button decreaseBtn;
  private final Button maxBtn;
  private final Button minBtn;
  private final NumberAxis yAxis;

  /**
   * Creates a new stock view and initializes all user interface components.
   */
  public StockView() {
    setSpacing(10);
    setPadding(new Insets(30));

    setAlignment(Pos.TOP_CENTER);
    getStyleClass().add("stock-view");

    symbolLabel = new Label();
    symbolLabel.getStyleClass().add("medium-text");

    companyLabel = new Label();
    companyLabel.getStyleClass().add("medium-text");

    currentPriceLabel = new Label();
    currentPriceLabel.getStyleClass().add("current-price");

    highestPriceLabel = new Label();
    highestPriceLabel.getStyleClass().add("medium-text");

    lowestPriceLabel = new Label();
    lowestPriceLabel.getStyleClass().add("medium-text");

    NumberAxis xAxis = new NumberAxis();
    xAxis.setLabel("Week");
    xAxis.getStyleClass().add("small-text");

    yAxis = new NumberAxis();
    yAxis.setLabel("Price");
    yAxis.getStyleClass().add("small-text");

    priceChart = ChartFactory.createChart(xAxis, yAxis);

    buyStock = new Label();
    buyStock.getStyleClass().add("medium-text");

    totalCostLabel = new Label("Total cost: $0");
    totalCostLabel.getStyleClass().add("medium-text");

    commissionLabel = new Label("Commission: $0");
    commissionLabel.getStyleClass().add("medium-text");

    remainingMoneyLabel = new Label("Remaining balance: $0");
    remainingMoneyLabel.getStyleClass().add("medium-text");

    increaseBtn = new Button("+");
    increaseBtn.getStyleClass().add("light-button");

    decreaseBtn = new Button("-");
    decreaseBtn.getStyleClass().add("light-button");

    maxBtn = new Button("Max");
    maxBtn.getStyleClass().add("light-button");

    minBtn = new Button("Min");
    minBtn.getStyleClass().add("light-button");

    quantityTextField = new TextField();
    quantityTextField.getStyleClass().add("input-field");

    quantityTextField.setPromptText("Enter stock quantity");

    HBox quantityBox = QuantityControlFactory.createQuantityBox(
            minBtn,
            decreaseBtn,
            quantityTextField,
            increaseBtn,
            maxBtn
    );


    buyBtn = new Button("Buy shares");
    buyBtn.getStyleClass().add("light-button");

    backBtn = new Button("Back");
    backBtn.getStyleClass().add("light-button");

    getChildren().addAll(
            symbolLabel,
            companyLabel,
            highestPriceLabel,
            lowestPriceLabel,
            currentPriceLabel,
            priceChart,
            buyStock,
            quantityBox,
            totalCostLabel,
            commissionLabel,
            remainingMoneyLabel,
            buyBtn,
            backBtn
    );
  }

  /**
   * Updates the view with information about the selected stock.
   *
   * @param stock the stock whose information is displayed
   */
  public void setStockInfo(Stock stock) {
    symbolLabel.setText("Symbol: " + stock.getSymbol());
    companyLabel.setText("Company: " + stock.getCompany());
    currentPriceLabel.setText("Current price: $" + stock.getSalesPrice());
    highestPriceLabel.setText("Highest price: $" + stock.getHighestPrice());
    lowestPriceLabel.setText("Lowest price: $" + stock.getLowestPrice());
    buyStock.setText("Buy shares in this stock");

    PriceChartUtil.updateChart(
            priceChart,
            yAxis,
            stock.getSymbol(),
            stock.getHistoricalPrices(),
            stock.getLowestPrice(),
            stock.getHighestPrice()
    );
  }

  public TextField getQuantityTextField() {
    return quantityTextField;
  }

  public Label getTotalCostLabel() {
    return totalCostLabel;
  }

  public Label getCommissionLabel() {
    return commissionLabel;
  }

  public Label getRemainingMoneyLabel() {
    return remainingMoneyLabel;
  }

  public Button getBuyBtn() {
    return buyBtn;
  }

  public Button getBackBtn() {
    return backBtn;
  }

  public Button getIncreaseBtn() {
    return increaseBtn;
  }

  public Button getDecreaseBtn() {
    return decreaseBtn;
  }

  public Button getMaxBtn() {
    return maxBtn;
  }

  public Button getMinBtn() {
    return minBtn;
  }
}
