package edu.ntnu.prog2;

import edu.ntnu.prog2.controller.*;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
  private Stage stage;
  private static Scene scene;

  @Override
  public void start(Stage stage) {

    this.stage = stage;
    scene = new Scene(new VBox(), 600, 450);
    scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

    switchToWelcome();

    stage.setTitle("Millions");
    stage.setScene(scene);
    stage.setMaximized(true);
    stage.show();
  }

  public void switchToWelcome() {
    WelcomeView welcomeView = new WelcomeView(stage);
    new WelcomeController(welcomeView, this);
    scene.setRoot(welcomeView);
  }

  public void switchToMainView(GameController controller, Player player, Exchange exchange) {
    MainView mainView = new MainView(player, exchange);
    new MainController(mainView, controller, player, exchange, this);
    scene.setRoot(mainView);
  }

  public void switchToPortfolioView(GameController controller, Player player, Exchange exchange) {
    PortfolioView portfolioView = new PortfolioView(this, controller, player, exchange);
    new PortfolioController(portfolioView, player, exchange, controller, this);
    scene.setRoot(portfolioView);
  }

  public void switchToTransactionView(GameController controller, Player player, Exchange exchange) {
    TransactionView transactionView = new TransactionView();
    new TransactionController(transactionView, player, exchange, controller, this);
    scene.setRoot(transactionView);
  }

  public void switchToGameOverView(Player player, Exchange exchange) {
    GameOverView gameOverView = new GameOverView();
    new GameOverController(gameOverView, player, exchange, this);
    scene.setRoot(gameOverView);
  }

  public void showPopupMessage(String messageToShow, Alert.AlertType type) {
    Alert alert = new Alert(type);
    alert.setContentText(messageToShow);
    alert.showAndWait();
  }
}
