package com.vault.util;

import javafx.application.Platform;
import javafx.scene.control.Alert;

public class Toast {
    public static void show(String message) {
        Platform.runLater(() -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION, message);
            a.setHeaderText(null);
            a.show();
        });
    }
}
