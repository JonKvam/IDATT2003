package edu.ntnu.prog2.view;

import edu.ntnu.prog2.model.Share;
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

public class SellStockView extends VBox {
  private final Label symbolLabel;
  private final Label companyLabel;
  private final Label currentPriceLabel;
  private final Label ownedSharesLabel;
  private final Label grossValueLabel;
  private final Label commissionLabel;
  private final Label netValueLabel;
  private final Label sellShare;
  private final TextField quantityTextField;
  private final Button maxBtn;
  private final Button minBtn;
  private final Button increaseBtn;
  private final Button decreaseBtn;
  private final Button sellBtn;
  private final Button backBtn;
  private final LineChart<Number, Number> priceChart;
  private final NumberAxis yAxis;

  public SellStockView() {
    setSpacing(10);
    setPadding(new Insets(30));

    setAlignment(Pos.TOP_CENTER);
    getStyleClass().add("stock-view");

    symbolLabel = new Label("Symbol");
    companyLabel = new Label("Company");
    currentPriceLabel = new Label("Current Price");
    ownedSharesLabel = new Label("Owned Shares");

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

    sellShare = new Label();
    grossValueLabel = new Label("Gross value: $0");
    commissionLabel = new Label("Commission: $0");
    netValueLabel = new Label("Net Value: $0");

    increaseBtn = new Button("+");
    decreaseBtn = new Button("-");
    maxBtn = new Button("Max");
    minBtn = new Button("Min");
    quantityTextField = new TextField();
    quantityTextField.setPromptText("Quantity to sell");

    HBox quantityBox = new HBox(10);
    quantityBox.setAlignment(Pos.CENTER);
    quantityBox.getChildren().addAll(
            minBtn,
            decreaseBtn,
            quantityTextField,
            increaseBtn,
            maxBtn
    );

    sellBtn = new Button("Sell shares");
    backBtn = new Button("Back");

    getChildren().addAll(
            symbolLabel,
            companyLabel,
            currentPriceLabel,
            ownedSharesLabel,
            priceChart,
            sellShare,
            quantityBox,
            grossValueLabel,
            commissionLabel,
            netValueLabel,
            sellBtn,
            backBtn
    );
  }

  public void setShareInfo(Share share) {
    symbolLabel.setText("Symbol" + share.getStock().getSymbol());
    companyLabel.setText("Company" + share.getStock().getCompany());
    currentPriceLabel.setText("Current price: $" + share.getStock().getSalesPrice());
    ownedSharesLabel.setText("Owned shares: " + share.getQuantity());

    priceChart.getData().clear();
    XYChart.Series<Number, Number> series = new XYChart.Series<>();
    series.setName(share.getStock().getSymbol());
    for (int i = 0; i < share.getStock().getHistoricalPrices().size(); i++) {
      series.getData().add(new XYChart.Data<>(i + 1, share.getStock().getHistoricalPrices().get(i)));
    }
    priceChart.getData().add(series);

    double minPrice = share.getStock().getLowestPrice().doubleValue();
    double maxPrice = share.getStock().getHighestPrice().doubleValue();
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

  public Label getGrossValueLabel() {
    return grossValueLabel;
  }

  public Label getCommissionLabel() {
    return commissionLabel;
  }

  public Label getNetValueLabel() {
    return netValueLabel;
  }

  public Button getSellBtn() {
    return sellBtn;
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
