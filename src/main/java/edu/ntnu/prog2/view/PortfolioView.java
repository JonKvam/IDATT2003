package edu.ntnu.prog2.view;

import edu.ntnu.prog2.factory.HeaderFactory;
import edu.ntnu.prog2.factory.PortfolioListFactory;
import edu.ntnu.prog2.model.Share;
import java.util.function.Consumer;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/**
 * View responsible for displaying the players portfolio.
 *
 * <p>The view displays information about the players current balance,
 * net worth, trading status and owned shares.
 * it also provides navigation buttons for switching the game view</p>
 *
 * @author Nicolai
 */
public class PortfolioView extends StackPane {
  private final ListView<Share> portfolioList;
  private final Label moneyLabel;
  private final Label weekLabel;
  private final Label netWorthLabel;
  private final Label status;
  private final Button exchangeBtn;
  private final Button transactionBtn;
  private final StackPane overlayPane;

  /**
   * Creates a new portfolio view and initializes all user interface components.
   */
  public  PortfolioView() {

    VBox contentBox = new VBox(10);
    contentBox.setPadding(new Insets(30));

    exchangeBtn =  new Button(" Stock Exchange");
    exchangeBtn.getStyleClass().add("button-big");

    transactionBtn =  new Button("Transaction");
    transactionBtn.getStyleClass().add("button-big");

    Button portfolioBtn = new Button("Portfolio");
    portfolioBtn.getStyleClass().add("button-big");

    HBox topMenu = new HBox(20);

    topMenu.getChildren().addAll(exchangeBtn, transactionBtn, portfolioBtn);

    Label headerLabel = new Label("Portfolio");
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

    HBox listHeader = HeaderFactory.createHeaderWithSpacer(
            new String[] {
                "Stock",
                "Quantity",
                "Buy price",
                "Current price"
            },
            new double[] {0.20, 0.20, 0.20, 0.20},
            "See stock info"
    );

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

  /**
   * Sets the cell factory used for displaying shares in the portfolio list.
   *
   * @param action the action to perform when the user selects a share.
   */
  public void setShareCellFactory(Consumer<Share> action) {
    portfolioList.setCellFactory(PortfolioListFactory.createShareCellFactory(action));
  }

  /**
   * Displays a sell stock view as an overlay on top of the portfolio view.
   *
   * @param sellView the sell stock view to display
   */
  public void showOverlay(SellStockView sellView) {
    overlayPane.getChildren().clear();
    sellView.setMaxWidth(800);
    sellView.setMaxHeight(700);
    overlayPane.getChildren().add(sellView);
    overlayPane.setVisible(true);
    sellView.getBackBtn().setOnAction(e -> overlayPane.setVisible(false));
  }

  /**
   * Displays a transaction receipt as an overlay on top of the portfolio view.
   *
   * @param receiptView the receipt view to display
   */
  public void showReceiptOverlay(ReceiptView receiptView) {
    overlayPane.getChildren().clear();
    receiptView.setMaxWidth(500);
    receiptView.setMaxHeight(500);
    overlayPane.getChildren().add(receiptView);
    overlayPane.setVisible(true);
    receiptView.getCloseBtn().setOnAction(e -> overlayPane.setVisible(false));
  }
}
