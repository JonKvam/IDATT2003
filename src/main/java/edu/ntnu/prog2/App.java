package edu.ntnu.prog2;

import edu.ntnu.prog2.controller.GameController;
import edu.ntnu.prog2.controller.GameOverController;
import edu.ntnu.prog2.controller.MainController;
import edu.ntnu.prog2.controller.PortfolioController;
import edu.ntnu.prog2.controller.TransactionController;
import edu.ntnu.prog2.controller.WelcomeController;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.GameOverView;
import edu.ntnu.prog2.view.MainView;
import edu.ntnu.prog2.view.PortfolioView;
import edu.ntnu.prog2.view.TransactionView;
import edu.ntnu.prog2.view.WelcomeView;
import java.util.Objects;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Main application class for the Millions stock market game.
 *
 * <p>This class is responsible for starting the JavaFX application,
 * managing scene navigation between views and display popup messages</p>
 *
 * @author Nicolai
 */
public class App extends Application {
  private Stage stage;
  private static Scene scene;

  /**
   * Starts the JavaFX application.
   *
   * @param stage the primary application stage
   */
  @Override
  public void start(Stage stage) {

    this.stage = stage;
    scene = new Scene(new VBox(), 600, 450);
    scene.getStylesheets()
            .add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());

    switchToWelcome();

    stage.setTitle("Millions");
    stage.setScene(scene);
    stage.setMaximized(true);
    stage.show();
  }

  /**
   * Switches the application to the welcome view.
   */
  public void switchToWelcome() {
    WelcomeView welcomeView = new WelcomeView(stage);
    new WelcomeController(welcomeView, this);
    scene.setRoot(welcomeView);
  }

  /**
   * Switches the application to the main view.
   *
   * @param controller the game controller responsible for game actions
   * @param player the player playing the game
   * @param exchange the stock exchange used in the game
   */
  public void switchToMainView(GameController controller, Player player, Exchange exchange) {
    MainView mainView = new MainView(player, exchange);
    new MainController(mainView, controller, player, exchange, this);
    scene.setRoot(mainView);
  }

  /**
   * Switches the application to the portfolio view.
   *
   * @param controller the game controller responsible for game actions
   * @param player the player playing the game
   * @param exchange the stock exchange used in the game
   */
  public void switchToPortfolioView(GameController controller, Player player, Exchange exchange) {
    PortfolioView portfolioView = new PortfolioView();
    new PortfolioController(portfolioView, player, exchange, controller, this);
    scene.setRoot(portfolioView);
  }

  /**
   * Switches the application to the transaction view.
   *
   * @param controller the game controller responsible for game actions
   * @param player the player playing the game
   * @param exchange the stock exchange used in the game
   */
  public void switchToTransactionView(GameController controller, Player player, Exchange exchange) {
    TransactionView transactionView = new TransactionView();
    new TransactionController(transactionView, player, exchange, controller, this);
    scene.setRoot(transactionView);
  }

  /**
   * Switches the application to the game over screen.
   *
   * @param player the player playing the game
   * @param exchange the stock exchange used in the game
   */
  public void switchToGameOverView(Player player, Exchange exchange) {
    GameOverView gameOverView = new GameOverView();
    new GameOverController(gameOverView, player, exchange, this);
    scene.setRoot(gameOverView);
  }

  /**
   * Displays a popup dialog containing a message.
   *
   * @param messageToShow the message to display
   * @param type the type of alert to display
   */
  public void showPopupMessage(String messageToShow, Alert.AlertType type) {
    Alert alert = new Alert(type);
    alert.setContentText(messageToShow);
    alert.showAndWait();
  }
}
