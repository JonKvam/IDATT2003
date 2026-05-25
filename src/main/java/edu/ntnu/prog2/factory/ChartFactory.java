package edu.ntnu.prog2.factory;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;

public final class ChartFactory {

  private ChartFactory() {}

  public static LineChart<Number, Number> createChart(NumberAxis xAxis, NumberAxis yAxis) {
    LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);

    chart.setTitle("Price History");
    chart.setPrefSize(400, 300);
    chart.setAnimated(false);
    chart.setLegendVisible(false);
    chart.setHorizontalGridLinesVisible(false);
    chart.setVerticalGridLinesVisible(false);

    return chart;
  }
}