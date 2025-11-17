package com.vault.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import com.vault.util.Config;

import java.io.File;

public class SettingsController {

    @FXML private TextField directoryField;
    @FXML private Label statusLabel;
    @FXML private Button browseButton;

    private String selectedDirectory;

    @FXML
    private void initialize() {
        // Load existing path from config.properties
        selectedDirectory = Config.getDownloadDirectory();
        directoryField.setText(selectedDirectory != null ? selectedDirectory : "Not set");
    }

    @FXML
    private void onChooseDirectory() {
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Choose Download Directory");
        File dir = chooser.showDialog(new Stage());
        if (dir != null) {
            selectedDirectory = dir.getAbsolutePath();
            directoryField.setText(selectedDirectory);
            statusLabel.setText("");
        }
    }

    @FXML
    private void onSaveSettings() {
        if (selectedDirectory != null && !selectedDirectory.isBlank()) {
            Config.setDownloadDirectory(selectedDirectory);
            statusLabel.setText("Download directory saved successfully!");
        } else {
            statusLabel.setText("Please select a valid directory first.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }
}
