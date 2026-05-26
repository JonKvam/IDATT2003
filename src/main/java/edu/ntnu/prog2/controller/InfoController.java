package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.InfoView;

/**
 * Controller responsible for handling the info view.
 *
 * <p>This controller manages user interactions in the {@link InfoView}
 * and is responsible for handling navigation actions</p>
 *
 *  @author Nicolai
 */
public class InfoController {

  /**
   * Constructor for InfoController.
   *
   * @param view the info view.
   * @param app the application used for navigating between views
   * @param gameController the controller used for game actions
   * @param player the player to commit actions
   * @param exchange exchange for which actions occur
   */
  public InfoController(InfoView view, App app, GameController gameController, Player player, Exchange exchange) {
    view.getCloseBtn().setOnAction(event ->
            app.switchToMainView(gameController, player, exchange));
  }
}
