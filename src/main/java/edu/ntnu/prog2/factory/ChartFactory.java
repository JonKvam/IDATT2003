package edu.ntnu.prog2.factory;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;

/**
 * Factory for creating line charts.
 *
 * <p>This factory provides a reusable way of creating {@link LineChart}
 * instances with a consistent appearance.</p>
 *
 * @author Nicolai
 */
public final class ChartFactory {

  /**
   * Private constructor to prevent instantiation of this class.
   */
  private ChartFactory() {}

  /**
   * Creates a line chart with the specific axes.
   *
   * @param xAxis the horizontal axis
   * @param yAxis the vertical axis
   * @return a specified linechart
   */
  public static LineChart<Number, Number> createChart(NumberAxis xAxis, NumberAxis yAxis) {
    LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);

    chart.setPrefSize(400, 300);
    chart.setAnimated(false);
    chart.setLegendVisible(false);
    chart.setHorizontalGridLinesVisible(false);
    chart.setVerticalGridLinesVisible(false);

    return chart;
  }
}