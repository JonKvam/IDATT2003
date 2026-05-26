package edu.ntnu.prog2.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class GameOverView extends VBox {
  private final Label playerNameLabel;
  private final Label weekLabel;
  private final Label startMoneyLabel;
  private final Label netWorthLabel;
  private final Label statusLabel;

  private final Button playAgainBtn;
  private final Button exitBtn;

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

  public void setGameInfo(String playerName, int weeks, String money, String netWorth, String status) {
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
