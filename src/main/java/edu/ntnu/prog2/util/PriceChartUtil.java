package edu.ntnu.prog2.util;

import java.math.BigDecimal;
import java.util.List;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

/**
 * Utility class for updating and configuring stock price chart.
 *
 * <p>This class contains methods for displaying historical stock prices
 * in a line chart</p>
 *
 * @author Nicolai
 */
public final class PriceChartUtil {

  private PriceChartUtil() {}

  /**
   * Utility class for updating and configuring stock price charts.
   *
   * @param chart the chart to update
   * @param yAxis the y-axis of the chart
   * @param seriesName the name of the data series
   * @param prices the historical stock prices to display
   * @param min the lowest stock price in the series
   * @param max the highest stock price in the series
   */
  public static void updateChart(
          LineChart<Number, Number> chart,
          NumberAxis yAxis,
          String seriesName,
          List<BigDecimal> prices,
          BigDecimal min,
          BigDecimal max
  ) {

    chart.getData().clear();

    XYChart.Series<Number, Number> series = new XYChart.Series<>();

    series.setName(seriesName);

    for (int i = 0; i < prices.size(); i++) {
      series.getData().add(new XYChart.Data<>(i + 1, prices.get(i))
      );
    }

    chart.getData().add(series);

    double minPrice = min.doubleValue();
    double maxPrice = max.doubleValue();

    double range = maxPrice - minPrice;
    double padding = Math.max(range * 0.1, 1);

    double lower = Math.max(0, Math.floor((minPrice - padding) / 10.0) * 10);

    double upper = Math.ceil((maxPrice + padding) / 10.0) * 10;

    yAxis.setAutoRanging(false);
    yAxis.setLowerBound(lower);
    yAxis.setUpperBound(upper);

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
}