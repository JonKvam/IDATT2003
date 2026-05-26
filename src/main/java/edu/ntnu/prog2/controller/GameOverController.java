package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.GameOverView;
import javafx.application.Platform;

/**
 * Controller responsible for handling the game over screen.
 *
 * <p>This controller gives the {@link GameOverView} information
 * about the completed game and handles user interactions</p>
 *
 * @author Nicolai
 */
public class GameOverController {

  /**
   * Constructor for GameOverController.
   *
   * @param view the gameOverView
   * @param player the player to commit actions
   * @param exchange exchange for which actions occur
   * @param app the application used for navigating between views
   */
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
