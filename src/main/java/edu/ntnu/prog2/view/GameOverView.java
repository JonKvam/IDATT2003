package edu.ntnu.prog2.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * View displayed when the game has ended.
 *
 * <p>This view presents a summary of the players performance
 * and provides the option to start a new game or exit the game</p>
 *
 * @author Nicolai
 */
public class GameOverView extends VBox {
  private final Label playerNameLabel;
  private final Label weekLabel;
  private final Label startMoneyLabel;
  private final Label netWorthLabel;
  private final Label statusLabel;

  private final Button playAgainBtn;
  private final Button exitBtn;

  /**
   * Creates a new GameOverView and initializes the user interface
   * components used ro display the final game results.
   */
  public GameOverView() {
    setSpacing(15);
    setPadding(new Insets(30));
    setAlignment(Pos.CENTER);

    playerNameLabel = new Label();
    playerNameLabel.getStyleClass().add("p");

    weekLabel = new Label();
    weekLabel.getStyleClass().add("p");

    startMoneyLabel = new Label();
    startMoneyLabel.getStyleClass().add("p");

    netWorthLabel = new Label();
    netWorthLabel.getStyleClass().add("p");

    statusLabel = new Label();
    statusLabel.getStyleClass().add("p");

    playAgainBtn = new Button("Play again");
    playAgainBtn.getStyleClass().add("button-big");

    exitBtn = new Button("Exit");
    exitBtn.getStyleClass().add("button-big");

    getChildren().addAll(
            playerNameLabel,
            weekLabel,
            startMoneyLabel,
            netWorthLabel,
            statusLabel,
            playAgainBtn,
            exitBtn
    );
  }

  /**
   * Updates the view with information about the completed game.
   *
   * @param playerName the name of the player
   * @param weeks the number of weeks played
   * @param money the players staring money
   * @param netWorth the players final net worth
   * @param status the players final trading status
   */
  public void setGameInfo(
          String playerName,
          int weeks,
          String money,
          String netWorth,
          String status
  ) {
    playerNameLabel.setText("Player Name: " + playerName);
    weekLabel.setText("Week: " + weeks);
    startMoneyLabel.setText("Start Money: " + money);
    netWorthLabel.setText("Net Worth: " + netWorth);
    statusLabel.setText("Trading Status: " + status);
  }

  public Button getPlayAgainBtn() {
    return playAgainBtn;
  }

  public Button getExitBtn() {
    return exitBtn;
  }
}
