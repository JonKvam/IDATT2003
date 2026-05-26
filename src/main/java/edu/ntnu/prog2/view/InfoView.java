package edu.ntnu.prog2.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * View responsible for displaying information about the game.
 *
 * <p>This view presents instructions and tips about how to
 * play the game</p>
 *
 * @author Nicolai
 */
public class InfoView extends VBox {
  private final Button closeBtn;

  /**
   * Creates a new information view containing game instructions adn tips.
   */
  public InfoView() {
    setSpacing(10);
    setPadding(new Insets(30));

    setAlignment(Pos.TOP_CENTER);
    getStyleClass().add("stock-view");

    Label title = new Label("Info");
    title.getStyleClass().add("h1");

    Label howToPlayHeader = new Label("How to play MILLIONS");
    howToPlayHeader.getStyleClass().add("medium-text");

    Label howToPlay = new Label(
            "The aim of the game is to trade your way to riches,"
                    + " purchasing and selling stocks. "
                    + "You will get a score at the end of your session based on"
                    + " how much wealth you have managed to accumulate."
    );
    howToPlay.getStyleClass().add("small-text");
    howToPlay.setWrapText(true);

    Label earnMoneyHeader = new Label("Earn Money");
    earnMoneyHeader.getStyleClass().add("medium-text");

    Label earnMoney = new Label(
            "To expand your portfolio and conquer the world of trading"
                    + " you have to buy stocks and sell them (hopefully for a profit)."
                    + " See a stock you like? Press the [See More] button to track it’s"
                    + " development over time and buy a share! "
    );
    earnMoney.getStyleClass().add("small-text");
    earnMoney.setWrapText(true);

    Label portfolioHeader = new Label("Portfolio");
    portfolioHeader.getStyleClass().add("medium-text");

    Label portfolio = new Label(
            "Should you want to liquidate your assets you will find all your shares"
                    + " and stocks eligible for sale in your stock portfolio."
                    + " If you buy and sell a lot of stocks and start to feel dizzy,"
                    + " don’t panic, your progress and all your actions will be tracked in"
                    + " the stock transaction tab."
    );
    portfolio.getStyleClass().add("small-text");
    portfolio.setWrapText(true);

    Label trendsHeader = new Label("Trends");
    trendsHeader.getStyleClass().add("medium-text");

    Label trends = new Label(
            "To hinder complete randomness, the stocks will be more inclined"
                    + " to follow it’s owned trend. If a stock is performing well it’s"
                    + " also more likely to do so in the near future, but be aware,"
                    + " if the trend turns you might loose all your profits."
    );
    trends.getStyleClass().add("small-text");
    trends.setWrapText(true);

    Label millionsHeader = new Label("Become a MILLIONS millionaire");
    millionsHeader.getStyleClass().add("medium-text");

    Label millions = new Label(
            "Follow the trends, buy some stocks and liquidate your way to riches."
                    + " Become the millionaire you could only dream of in MILLIONS!"
    );
    millions.getStyleClass().add("small-text");
    millions.setWrapText(true);

    closeBtn = new Button("Close");
    closeBtn.getStyleClass().add("light-button");

    getChildren().addAll(
            title,
            howToPlayHeader,
            howToPlay,
            earnMoneyHeader,
            earnMoney,
            portfolioHeader,
            portfolio,
            trendsHeader,
            trends,
            millionsHeader,
            millions,
            closeBtn
    );
  }

  public Button getCloseBtn() {
    return closeBtn;
  }
}
