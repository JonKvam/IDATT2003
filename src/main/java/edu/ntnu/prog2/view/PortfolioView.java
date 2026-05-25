package edu.ntnu.prog2.view;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.controller.GameController;
import edu.ntnu.prog2.controller.SellStockController;
import edu.ntnu.prog2.controller.StockController;
import edu.ntnu.prog2.factory.PortfolioHeaderFactory;
import edu.ntnu.prog2.factory.PortfolioListFactory;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Share;
import edu.ntnu.prog2.service.Exchange;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.function.Consumer;

public class PortfolioView extends StackPane {
  private final ListView<Share> portfolioList;
  private Label moneyLabel;
  private Label weekLabel;
  private Label netWorthLabel;
  private Button sellBtn;
  private Button backBtn;
  private TextField sellQuantityField;
  private final Button exchangeBtn;
  private final Button transactionBtn;
  private final Button portfolioBtn;
  private StackPane overlayPane;

  public  PortfolioView() {

    VBox contentBox = new VBox(10);
    contentBox.setPadding(new Insets(30));

    exchangeBtn =  new Button(" Stock Exchange");
    transactionBtn =  new Button(" Stock Transaction");
    portfolioBtn =  new Button(" Stock Portfolio");

    HBox topMenu = new HBox(20);

    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn);

    moneyLabel = new Label();
    netWorthLabel = new Label();
    weekLabel = new Label();

    portfolioList = new ListView<>();
    portfolioList.setPrefHeight(300);
    portfolioList.setPrefWidth(500);

    HBox listHeader = PortfolioHeaderFactory.createHeader();

    VBox centerBox = new VBox(20);
    centerBox.getChildren().addAll(
            moneyLabel,
            netWorthLabel,
            weekLabel,
            listHeader,
            portfolioList
    );

    contentBox.getChildren().addAll(topMenu, centerBox);

    overlayPane = new StackPane();
    overlayPane.setVisible(false);
    overlayPane.getStyleClass().add("overlay-pane");

    getChildren().addAll(contentBox, overlayPane);
  }

  public ListView<Share> getPortfolioList() {
    return portfolioList;
  }

  public Label getMoneyLabel() {
    return moneyLabel;
  }

  public Label getNetWorthLabel() {
    return netWorthLabel;
  }

  public Label getWeekLabel() {
    return weekLabel;
  }

  public TextField getSellQuantityField() {
    return sellQuantityField;
  }

  public Button getSellBtn() {
    return sellBtn;
  }

  public Button getExchangeBtn() {
    return exchangeBtn;
  }

  public Button getTransactionBtn() {
    return transactionBtn;
  }

  public Button getPortfolioBtn() {
    return portfolioBtn;
  }

  public void setShareCellFactory(Consumer<Share> action) {
    portfolioList.setCellFactory(PortfolioListFactory.createShareCellFactory(action));
  }

  public void showOverlay(SellStockView sellView) {
    overlayPane.getChildren().clear();
    sellView.setMaxWidth(600);
    sellView.setMaxHeight(600);
    overlayPane.getChildren().add(sellView);
    overlayPane.setVisible(true);
    sellView.getBackBtn().setOnAction(e -> overlayPane.setVisible(false));
  }
}
