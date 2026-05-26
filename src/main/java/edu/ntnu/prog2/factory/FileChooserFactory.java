package edu.ntnu.prog2.factory;

import javafx.stage.FileChooser;

/**
 * Factory class for creating filechooser instances.
 *
 * <p>This factory centralizes the configuration of file choosers used in
 * the application.</p>
 *
 * @author Nicolai
 */
public final class FileChooserFactory {

  /**
   * Private constructor to prevent instantiation of this class.
   */
  private FileChooserFactory() {}

  /**
   * Creates a file chooser for selecting csv files.
   *
   * @return a specified file chooser for csv files
   */
  public static FileChooser createCsvChooser() {
    FileChooser chooser = new FileChooser();
    chooser.setTitle("Select a File");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV files", "*.csv"));
    return chooser;
  }
}