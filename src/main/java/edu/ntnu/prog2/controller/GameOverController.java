package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.GameOverView;
import javafx.application.Platform;

public class GameOverController {
  public GameOverController(GameOverView view, Player player, Exchange exchange, App app) {
    view.setGameInfo(
            player.getName(),
            exchange.getWeek(),
            player.getStartingMoney().toString(),
            player.getNetWorth().toString(),
            player.getTradingStatus()
    );

    view.getPlayAgainBtn().setOnAction(e -> app.switchToWelcome());

    view.getExitBtn().setOnAction(e -> Platform.exit());
  }
}
