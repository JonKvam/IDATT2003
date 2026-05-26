package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.InfoView;

public class InfoController {

  public InfoController(InfoView view, App app, GameController gameController, Player player, Exchange exchange) {
    view.getCloseBtn().setOnAction(event ->
            app.switchToMainView(gameController, player, exchange));
  }
}
