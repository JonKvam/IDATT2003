package edu.ntnu.prog2.factory;

import javafx.stage.FileChooser;

public final class FileChooserFactory {

  private FileChooserFactory() {}

  public static FileChooser createCsvChooser() {
    FileChooser chooser = new FileChooser();
    chooser.setTitle("Select a File");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV files", "*.csv"));
    return chooser;
  }
}