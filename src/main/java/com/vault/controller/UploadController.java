package com.vault.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import com.vault.service.FileService;
import javafx.concurrent.Task;
import com.vault.util.Toast;

import java.io.File;

public class UploadController {

    @FXML private Button chooseFileBtn;
    @FXML private ProgressBar progressBar;
    @FXML private Label statusLabel;

    private final FileService fileService = new FileService();

    @FXML
    private void onChooseFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select File to Upload");
        File file = fileChooser.showOpenDialog(new Stage());

        if (file != null) {
            statusLabel.setText("Uploading: " + file.getName());
            progressBar.setVisible(true);

            Task<Void> task = fileService.uploadTask(file, false, null);
            progressBar.progressProperty().bind(task.progressProperty());
            task.messageProperty().addListener((obs, oldMsg, newMsg) -> statusLabel.setText(newMsg));

            task.setOnSucceeded(e -> {
                Toast.show("File uploaded successfully!");
                progressBar.setVisible(false);
            });

            task.setOnFailed(e -> {
                Toast.show("Upload failed: " + task.getException().getMessage());
                progressBar.setVisible(false);
            });

            new Thread(task).start();
        } else {
            statusLabel.setText("No file selected");
        }
    }
}
