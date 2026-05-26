package edu.ntnu.prog2.view;

import edu.ntnu.prog2.factory.ChartFactory;
import edu.ntnu.prog2.factory.QuantityControlFactory;
import edu.ntnu.prog2.model.Share;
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
 * View responsible for displaying information about a
 * share and allowing the user to sell owned shares.
 *
 * <p>The view presents details about the selected stock, including: company,
 * current price, number of owned shares, and a chart showing historical prices</p>
 *
 * @author Nicolai
 */
public class SellStockView extends VBox {
  private final Label symbolLabel;
  private final Label companyLabel;
  private final Label currentPriceLabel;
  private final Label ownedSharesLabel;
  private final Label grossValueLabel;
  private final Label commissionLabel;
  private final Label netValueLabel;
  private final TextField quantityTextField;
  private final Button maxBtn;
  private final Button minBtn;
  private final Button increaseBtn;
  private final Button decreaseBtn;
  private final Button sellBtn;
  private final Button backBtn;
  private final LineChart<Number, Number> priceChart;
  private final NumberAxis yAxis;

  /**
   * Creates a new sellStockView and initializes all user interface components.
   */
  public SellStockView() {
    setSpacing(10);
    setPadding(new Insets(30));

    setAlignment(Pos.TOP_CENTER);
    getStyleClass().add("stock-view");

    symbolLabel = new Label("Symbol: ");
    symbolLabel.getStyleClass().add("medium-text");

    companyLabel = new Label("Company: ");
    companyLabel.getStyleClass().add("medium-text");

    currentPriceLabel = new Label("Current Price: ");
    currentPriceLabel.getStyleClass().add("current-price");

    ownedSharesLabel = new Label("Owned Shares: ");
    ownedSharesLabel.getStyleClass().add("medium-text");

    NumberAxis xAxis = new NumberAxis();
    xAxis.setLabel("Week");
    xAxis.getStyleClass().add("small-text");
    yAxis = new NumberAxis();
    yAxis.setLabel("Price");
    yAxis.getStyleClass().add("small-text");

    priceChart = ChartFactory.createChart(xAxis, yAxis);

    Label sellShare = new Label();
    sellShare.getStyleClass().add("medium-text");

    grossValueLabel = new Label("Gross value: $0");
    grossValueLabel.getStyleClass().add("medium-text");

    commissionLabel = new Label("Commission: $0");
    commissionLabel.getStyleClass().add("medium-text");

    netValueLabel = new Label("Net Value: $0");
    netValueLabel.getStyleClass().add("medium-text");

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

    quantityTextField.setPromptText("Quantity to sell");

    HBox quantityBox = QuantityControlFactory.createQuantityBox(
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
            ownedSharesLabel,
            currentPriceLabel,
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

  /**
   * Updates the view with information about the selected share
   * and displays the stocks historical prices.
   *
   * @param share whose information is displayed.
   */
  public void setShareInfo(Share share) {
    symbolLabel.setText("Symbol: " + share.getStock().getSymbol());
    companyLabel.setText("Company: " + share.getStock().getCompany());
    currentPriceLabel.setText("Current price: $" + share.getStock().getSalesPrice());
    ownedSharesLabel.setText("Owned shares: " + share.getQuantity());

    PriceChartUtil.updateChart(
            priceChart,
            yAxis,
            share.getStock().getSymbol(),
            share.getStock().getHistoricalPrices(),
            share.getStock().getLowestPrice(),
            share.getStock().getHighestPrice()
    );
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
