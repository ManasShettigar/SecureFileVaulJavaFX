package com.vault.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.StackPane;
import javafx.scene.Node;
import javafx.scene.control.Label;
import com.vault.util.Toast;

public class DashboardController {

    @FXML private StackPane contentArea;
    @FXML private Label lblUser;

    @FXML
    private void initialize() {
        lblUser.setText("admin"); 
    }

    @FXML
    private void onUpload() {
        loadView("/fxml/upload.fxml");
    }

    @FXML
    private void onMyFiles() {
        loadView("/fxml/files.fxml");
    }

    @FXML
    private void onSearch() {
        loadView("/fxml/search.fxml");
    }

    @FXML
    private void onSettings() {
        loadView("/fxml/settings.fxml");
    }

    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Node node = loader.load();
            contentArea.getChildren().setAll(node);
        } catch (Exception e) {
            Toast.show("Failed to load view: " + fxmlPath);
            e.printStackTrace();
        }
    }
}
