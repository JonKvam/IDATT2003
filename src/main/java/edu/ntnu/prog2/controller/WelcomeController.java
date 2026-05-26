package edu.ntnu.prog2.controller;

import edu.ntnu.prog2.App;
import edu.ntnu.prog2.factory.FileChooserFactory;
import edu.ntnu.prog2.io.StockFileReader;
import edu.ntnu.prog2.model.Player;
import edu.ntnu.prog2.model.Stock;
import edu.ntnu.prog2.service.Exchange;
import edu.ntnu.prog2.view.WelcomeView;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.FileChooser;

/**
 * Controller for welcome screen, used to set up game.
 *
 * <p>Reads player input and .csv file and transitions the information
 * to main game upon a valid start.</p>
 *
 * @author Nicolai
 */
public class WelcomeController {

  private final WelcomeView welcomeView;
  private final App app;

  /**
   * Constructs a WelcomeController.
   *
   * @param welcomeView the view of which the controller manages
   * @param app the main application
   */
  public WelcomeController(
          WelcomeView welcomeView,
          App app
  ) {

    this.welcomeView = welcomeView;
    this.app = app;

    setupViewActions();
  }

  private void setupViewActions() {
    setupFileActions();
    welcomeView.setStartGameBtnOnAction(e -> {
      startGame();
    });
  }

  private void startGame() {
    String playerName = welcomeView.getPlayerName();
    String startCapitalText = welcomeView.getStartCapital();

    if (welcomeView.getSelectedFile() == null) {
      app.showPopupMessage("Please select a CSV file or choose the trading file", AlertType.ERROR);
      return;
    }

    BigDecimal startCapital;

    try {
      startCapital = new BigDecimal(startCapitalText);

      if (startCapital.compareTo(BigDecimal.ZERO) <= 0) {
        app.showPopupMessage("Start capital must be grater than 0", AlertType.ERROR);
        return;
      }
    } catch (NumberFormatException ex) {
      app.showPopupMessage("Start capital must be a valid number", AlertType.ERROR);
      return;
    }

    try {
      List<Stock> stocks = StockFileReader.readStocksFromFile(
              welcomeView.getSelectedFile().getAbsolutePath()
      );

      Player player = new Player(playerName, startCapital, startCapital);
      Exchange exchange = new Exchange("Stock Exchange", stocks);
      GameController gameController = new GameController(player, exchange);
      app.switchToMainView(gameController, player, exchange);
    } catch (IOException ex) {
      app.showPopupMessage("Error reading file", AlertType.ERROR);
    }
  }

  private void setupFileActions() {
    welcomeView.getChooseFileBtn().setOnAction(e -> {
      FileChooser chooser = FileChooserFactory.createCsvChooser();
      File file = chooser.showOpenDialog(null);

      if (file != null) {
        welcomeView.setSelectedFile(file);
        welcomeView.getSelectedFileLabel().setText(file.getAbsolutePath());
      }
    });

    welcomeView.getUseDefaultFileCheckBox().setOnAction(e -> loadDefaultFile());
  }

  private void loadDefaultFile() {
    boolean useDefault = welcomeView.getUseDefaultFileCheckBox().isSelected();

    welcomeView.getChooseFileBtn().setVisible(!useDefault);
    welcomeView.getChooseFileBtn().setManaged(!useDefault);

    if (!useDefault) {
      welcomeView.setSelectedFile(null);
      welcomeView.getSelectedFileLabel().setText("No file selected");
      return;
    }

    try {
      InputStream stream = getClass().getResourceAsStream("/sp500.csv");

      if (stream == null) {
        welcomeView.getSelectedFileLabel().setText("Could not find file");
        return;
      }

      File temp = File.createTempFile("sp500", ".csv");
      temp.deleteOnExit();
      Files.copy(stream, temp.toPath(), StandardCopyOption.REPLACE_EXISTING);
      welcomeView.setSelectedFile(temp);
      welcomeView.getSelectedFileLabel().setText("Using built-in S&P500 stock list");

    } catch (IOException ex) {
      welcomeView.getSelectedFileLabel().setText("Error loading stock file");
    }
  }
}