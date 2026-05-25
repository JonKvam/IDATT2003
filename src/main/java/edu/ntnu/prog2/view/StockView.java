package edu.ntnu.prog2.view;

import edu.ntnu.prog2.model.Stock;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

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

  public StockView() {
    setSpacing(10);
    setPadding(new Insets(30));

    setAlignment(Pos.TOP_CENTER);
    getStyleClass().add("stock-view");

    symbolLabel = new Label();
    companyLabel = new Label();
    currentPriceLabel = new Label();
    highestPriceLabel = new Label();
    lowestPriceLabel = new Label();

    NumberAxis xAxis = new NumberAxis();
    xAxis.setLabel("Week");
    yAxis = new NumberAxis();
    yAxis.setLabel("Price");

    priceChart = new LineChart<>(xAxis, yAxis);
    priceChart.setTitle("Price History");
    priceChart.setPrefSize(400, 300);
    priceChart.setAnimated(false);
    priceChart.setLegendVisible(false);
    priceChart.setHorizontalGridLinesVisible(false);
    priceChart.setVerticalGridLinesVisible(false);

    buyStock = new Label();
    totalCostLabel = new Label("Total cost: $0");
    commissionLabel = new Label("Commission: $0");
    remainingMoneyLabel = new Label("Remaining balance: $0");

    increaseBtn = new Button("+");
    decreaseBtn = new Button("-");
    maxBtn = new Button("Max");
    minBtn = new Button("Min");
    quantityTextField = new TextField();
    quantityTextField.setPromptText("Enter stock quantity");

    HBox quantityBox = new HBox(10);
    quantityBox.setAlignment(Pos.CENTER);
    quantityBox.getChildren().addAll(
            minBtn,
            decreaseBtn,
            quantityTextField,
            increaseBtn,
            maxBtn
    );


    buyBtn = new Button("Buy shares");
    backBtn = new Button("Back");

    getChildren().addAll(
            symbolLabel,
            companyLabel,
            currentPriceLabel,
            highestPriceLabel,
            lowestPriceLabel,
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

  public void setStockInfo(Stock stock) {
    symbolLabel.setText("Symbol: " + stock.getSymbol());
    companyLabel.setText("Company: " + stock.getCompany());
    currentPriceLabel.setText("Current price: $" + stock.getSalesPrice());
    highestPriceLabel.setText("Highest price: $" + stock.getHighestPrice());
    lowestPriceLabel.setText("Lowest price: $" + stock.getLowestPrice());
    buyStock.setText("Buy shares in this stock");

    priceChart.getData().clear();
    XYChart.Series<Number, Number> series = new XYChart.Series<>();
    series.setName(stock.getSymbol());
    for (int i = 0; i < stock.getHistoricalPrices().size(); i++) {
      series.getData().add(new XYChart.Data<>(i + 1, stock.getHistoricalPrices().get(i)));
    }
    priceChart.getData().add(series);

    double minPrice = stock.getLowestPrice().doubleValue();
    double maxPrice = stock.getHighestPrice().doubleValue();
    double range = maxPrice - minPrice;
    double padding = Math.max(range * 0.1, 1);

    double lowerBound = Math.max(0, Math.floor((minPrice - padding) / 10.0) * 10);
    double upperBound = Math.ceil((maxPrice + padding) / 10.0) * 10;

    yAxis.setAutoRanging(false);
    yAxis.setLowerBound(lowerBound);
    yAxis.setUpperBound(upperBound);

    if (range < 10) {
      yAxis.setTickUnit(1);
    } else if (range < 50) {
      yAxis.setTickUnit(5);
    } else if (range < 100) {
      yAxis.setTickUnit(10);
    } else if (range < 500) {
      yAxis.setTickUnit(50);
    } else {
      yAxis.setTickUnit(100);
    }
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
