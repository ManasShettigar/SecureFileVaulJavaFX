package com.vault.controller;

import com.vault.service.AuthService;
import com.vault.util.Toast;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;

    private final AuthService authService = new AuthService();

    @FXML
    private void onLogin(ActionEvent e) {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        loginButton.setDisable(true);

        authService.login(user, pass).thenAccept(ok -> {
            Platform.runLater(() -> { 
                loginButton.setDisable(false);
                if (ok) {
                    try {
                        Parent root = FXMLLoader.load(getClass().getResource("/fxml/dashboard.fxml"));
                        Stage stage = (Stage) loginButton.getScene().getWindow();
                        stage.setScene(new Scene(root, 900, 600));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        Toast.show("Failed to load dashboard: " + ex.getMessage());
                    }
                } else {
                    Toast.show("Invalid credentials. Try admin/password123");
                }
            });
        });
    }
}
