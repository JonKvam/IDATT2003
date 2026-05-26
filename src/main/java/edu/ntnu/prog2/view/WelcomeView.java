package edu.ntnu.prog2.view;

import java.io.File;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * View responsible for displaying the welcome screen.
 *
 * <p>The welcome view allows the player to enter a name,
 * choose a starting capital and select a stock file before
 * starting a game</p>
 *
 * @author Nicolai
 */
public class WelcomeView extends VBox {

  private final TextField nameField;
  private final TextField startCapital;
  private final Button startGameBtn;
  private final Button chooseFileBtn;
  private final Label selectedFileLabel;
  private final CheckBox useDefaultFileCheckBox;
  private File selectedFile;

  /**
   * Creates a new welcome view.
   *
   * @param stage the primary stage used for file selection dialogs
   */
  public WelcomeView(Stage stage) {
    setSpacing(10);
    setPadding(new Insets(30));
    setAlignment(Pos.CENTER);

    Label headerLabel = new Label("Millions");
    headerLabel.getStyleClass().add("h1");

    Label nameLabel = new Label("Enter your name:");
    nameLabel.getStyleClass().add("p");
    nameField = new TextField();
    nameField.setPromptText("Enter your name");
    nameField.setPrefWidth(400);
    nameField.setMaxWidth(400);
    nameField.getStyleClass().add("input-field");

    Label startCapitalLabel = new Label("Enter your starting capital:");
    startCapitalLabel.getStyleClass().add("p");
    startCapital = new TextField();
    startCapital.setPromptText("Enter your start capital");
    startCapital.setPrefWidth(400);
    startCapital.setMaxWidth(400);
    startCapital.getStyleClass().add("input-field");

    chooseFileBtn = new  Button("Choose File");
    chooseFileBtn.getStyleClass().add("button-big");

    useDefaultFileCheckBox = new CheckBox("Use default file");
    useDefaultFileCheckBox.getStyleClass().add("check-box");

    selectedFileLabel = new  Label("No File selected");
    selectedFileLabel.getStyleClass().add("p");


    startGameBtn = new Button("Start Game");
    startGameBtn.getStyleClass().add("button-big");

    getChildren().addAll(
            headerLabel,
            nameLabel,
            nameField,
            startCapitalLabel,
            startCapital,
            useDefaultFileCheckBox,
            chooseFileBtn,
            selectedFileLabel,
            startGameBtn);

  }

  public String getPlayerName() {
    return nameField.getText();
  }

  public String getStartCapital() {
    return startCapital.getText();
  }

  public File getSelectedFile() {
    return selectedFile;
  }

  public Button getChooseFileBtn() {
    return chooseFileBtn;
  }

  public CheckBox getUseDefaultFileCheckBox() {
    return useDefaultFileCheckBox;
  }

  public Label getSelectedFileLabel() {
    return selectedFileLabel;
  }

  public void setSelectedFile(File file) {
    this.selectedFile = file;
  }

  /**
   * Sets the action to perform when the start game  button is pressed.
   *
   * @param event the event handler to execute
   */
  public void setStartGameBtnOnAction(
          javafx.event.EventHandler<javafx.event.ActionEvent> event
  ) {
    startGameBtn.setOnAction(event);
  }
}
