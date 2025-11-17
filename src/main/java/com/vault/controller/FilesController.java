package com.vault.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.util.Callback;
import java.time.format.DateTimeFormatter;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.sql.SQLException;
import java.util.List;

import com.vault.model.FileMetadata;
import com.vault.model.DatabaseManager;
import com.vault.util.Config;
import com.vault.util.Toast;

public class FilesController {

    @FXML private TableView<FileMetadata> fileTable;
    @FXML private TableColumn<FileMetadata, String> nameColumn;
    @FXML private TableColumn<FileMetadata, Long> sizeColumn;
    @FXML private TableColumn<FileMetadata, String> uploadedColumn;
    @FXML private TableColumn<FileMetadata, Void> downloadColumn;
    @FXML private TableColumn<FileMetadata, Void> deleteColumn;

    private ObservableList<FileMetadata> files = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<>("size"));
        uploadedColumn.setCellValueFactory(c ->
            new SimpleStringProperty(
                c.getValue().getUploadedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
            )
        );

        loadFilesFromDB();
        addDownloadButton();
        addDeleteButton();
    }

    private void loadFilesFromDB() {
        List<FileMetadata> allFiles = DatabaseManager.getAllFiles();
        files.setAll(allFiles);
        fileTable.setItems(files);
    }

    // 🟢 Download button column
    private void addDownloadButton() {
        Callback<TableColumn<FileMetadata, Void>, TableCell<FileMetadata, Void>> cellFactory = col -> new TableCell<>() {
            private final Button btn = new Button("Download");

            {
                btn.setOnAction(e -> {
                    FileMetadata file = getTableView().getItems().get(getIndex());
                    handleDownload(file);
                });
                btn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        };
        downloadColumn.setCellFactory(cellFactory);
    }

    // 🔴 Delete button column
    private void addDeleteButton() {
        Callback<TableColumn<FileMetadata, Void>, TableCell<FileMetadata, Void>> cellFactory = col -> new TableCell<>() {
            private final Button btn = new Button("Delete");

            {
                btn.setOnAction(e -> {
                    FileMetadata file = getTableView().getItems().get(getIndex());
                    handleDelete(file);
                });
                btn.setStyle("-fx-background-color: #E53935; -fx-text-fill: white;");
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(btn);
                }
            }
        };
        deleteColumn.setCellFactory(cellFactory);
    }

    // 🟢 Handle file download
    private void handleDownload(FileMetadata file) {
        try {
            String downloadDir = Config.getDownloadDirectory();
            if (downloadDir == null || downloadDir.isEmpty()) {
                Toast.show("Please set your download directory in Settings first!");
                return;
            }

            File source = new File(file.getPath());
            File target = new File(downloadDir, source.getName());

            Files.copy(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
            Toast.show("File downloaded to: " + target.getAbsolutePath());

        } catch (IOException ex) {
            ex.printStackTrace();
            Toast.show("Download failed: " + ex.getMessage());
        }
    }

    // 🔴 Handle file deletion
    private void handleDelete(FileMetadata file) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete this file?", ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                try {
                    // delete from DB
                    DatabaseManager.deleteFile(file.getName());
//                    // optionally delete actual file
                    File f = new File(file.getPath());
                    if (f.exists()) f.delete();

                    Toast.show("File deleted!");
                    loadFilesFromDB(); // refresh table

                } catch (SQLException e) {
                    e.printStackTrace();
                    Toast.show("Error deleting file: " + e.getMessage());
                }
            }
        });
    }
}
