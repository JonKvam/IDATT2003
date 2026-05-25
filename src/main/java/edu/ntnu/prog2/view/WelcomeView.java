package edu.ntnu.prog2.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class WelcomeView extends VBox {

  private final TextField nameField;
  private final TextField startCapital;
  private final Button startGameBtn;
  private final Button chooseFileBtn;
  private final Label selectedFileLabel;
  private final Label nameLabel;
  private final Label startCapitalLabel;
  private final Label headerLabel;
  private final CheckBox useDefaultFileCheckBox;

  private File selectedFile;

  public WelcomeView(Stage stage) {
    setSpacing(10);
    setPadding(new Insets(30));
    setAlignment(Pos.CENTER);

    headerLabel = new Label("Millions");
    headerLabel.getStyleClass().add("h1");

    nameLabel = new Label("Enter your name:");
    nameField = new TextField();
    nameField.setPromptText("Enter your name");
    nameField.setPrefWidth(400);
    nameField.setMaxWidth(400);

    startCapitalLabel = new Label("Enter your starting capital:");
    startCapital = new TextField();
    startCapital.setPromptText("Enter your start capital");
    startCapital.setPrefWidth(400);
    startCapital.setMaxWidth(400);

    chooseFileBtn = new  Button("Choose File");
    useDefaultFileCheckBox = new CheckBox("Use default file");
    selectedFileLabel = new  Label("No File selected");


    startGameBtn = new Button("Start Game");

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

  public void setStartGameBtnOnAction(
          javafx.event.EventHandler<javafx.event.ActionEvent> event
  ) {
    startGameBtn.setOnAction(event);
  }
}
