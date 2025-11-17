package com.vault.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;

import com.vault.model.FileMetadata;
import com.vault.model.DatabaseManager;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class SearchController {

    @FXML private TextField searchField;
    @FXML private TableView<FileMetadata> searchTable;
    @FXML private TableColumn<FileMetadata, String> nameColumn;
    @FXML private TableColumn<FileMetadata, Long> sizeColumn;
    @FXML private TableColumn<FileMetadata, String> uploadedColumn;

    private ObservableList<FileMetadata> allFiles = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Setup columns
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        sizeColumn.setCellValueFactory(new PropertyValueFactory<>("size"));
        uploadedColumn.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getUploadedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))
        ));

        // ✅ Load data from DB
        loadFilesFromDB();

        // ✅ Bind real-time search filter
        searchField.textProperty().addListener((obs, old, val) -> {
            if (val == null || val.trim().isEmpty()) {
                searchTable.setItems(allFiles);
            } else {
                searchTable.setItems(allFiles.filtered(f ->
                    f.getName().toLowerCase().contains(val.toLowerCase())
                ));
            }
        });
    }

    private void loadFilesFromDB() {
        List<FileMetadata> dbFiles = DatabaseManager.getAllFiles();
        allFiles.setAll(dbFiles);
        searchTable.setItems(allFiles);
    }
}
