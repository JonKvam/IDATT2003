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
    weekLabel = new Label();
    startMoneyLabel = new Label();
    netWorthLabel = new Label();
    statusLabel = new Label();

    playAgainBtn = new Button("Play again");
    exitBtn = new Button("Exit");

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
