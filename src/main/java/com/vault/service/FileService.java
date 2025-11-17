package com.vault.service;

import java.io.File;

import com.vault.model.DatabaseManager;
import com.vault.util.HashUtil;

import javafx.concurrent.Task;

public class FileService {
    public Task<Void> uploadTask(File file, boolean encrypt, File encryptedOut) {
        return new Task<>() {
            @Override
            protected Void call() throws Exception {
                updateMessage("Calculating hash...");
                String hash = HashUtil.sha256(file);
                updateMessage("Saving metadata...") ;
                DatabaseManager.saveFileMetadata(file.getName(), file.length(), hash, file.getAbsolutePath());
                // encryption hook (For future Scope)
                if (encrypt && encryptedOut != null) {
                    updateMessage("Encrypting file...");
                  
                }
                updateMessage("Done");
                return null;
            }
        };
    }
}
