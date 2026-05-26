package edu.ntnu.prog2.view;

import edu.ntnu.prog2.factory.PortfolioHeaderFactory;
import edu.ntnu.prog2.factory.PortfolioListFactory;
import edu.ntnu.prog2.model.Share;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.function.Consumer;

public class PortfolioView extends StackPane {
  private final ListView<Share> portfolioList;
  private Label moneyLabel;
  private Label weekLabel;
  private Label netWorthLabel;
  private Label headerLabel;
  private Label status;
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
    exchangeBtn.getStyleClass().add("button-big");

    transactionBtn =  new Button("Transaction");
    transactionBtn.getStyleClass().add("button-big");

    portfolioBtn =  new Button("Portfolio");
    portfolioBtn.getStyleClass().add("button-big");

    HBox topMenu = new HBox(20);

    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn);

    headerLabel = new Label("Portfolio");
    headerLabel.getStyleClass().add("h1");

    moneyLabel = new Label();
    moneyLabel.getStyleClass().add("p");

    netWorthLabel = new Label();
    netWorthLabel.getStyleClass().add("p");

    weekLabel = new Label();
    weekLabel.getStyleClass().add("p");

    status = new Label();
    status.getStyleClass().add("p");

    portfolioList = new ListView<>();
    portfolioList.setPrefHeight(300);
    portfolioList.setPrefWidth(500);

    HBox listHeader = PortfolioHeaderFactory.createHeader();

    VBox centerBox = new VBox(20);
    centerBox.getChildren().addAll(
            headerLabel,
            moneyLabel,
            netWorthLabel,
            weekLabel,
            status,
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

  public Label getStatusLabel() {
    return status;
  }

  public Button getExchangeBtn() {
    return exchangeBtn;
  }

  public Button getTransactionBtn() {
    return transactionBtn;
  }

  public void setShareCellFactory(Consumer<Share> action) {
    portfolioList.setCellFactory(PortfolioListFactory.createShareCellFactory(action));
  }

  public void showOverlay(SellStockView sellView) {
    overlayPane.getChildren().clear();
    sellView.setMaxWidth(800);
    sellView.setMaxHeight(700);
    overlayPane.getChildren().add(sellView);
    overlayPane.setVisible(true);
    sellView.getBackBtn().setOnAction(e -> overlayPane.setVisible(false));
  }

  public void showReceiptOverlay(ReceiptView receiptView) {
    overlayPane.getChildren().clear();
    receiptView.setMaxWidth(500);
    receiptView.setMaxHeight(500);
    overlayPane.getChildren().add(receiptView);
    overlayPane.setVisible(true);
    receiptView.getCloseBtn().setOnAction(e -> overlayPane.setVisible(false));
  }
}
