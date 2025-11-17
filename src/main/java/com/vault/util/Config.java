package com.vault.util;

import java.io.*;
import java.util.Properties;

public class Config {
    private static final String CONFIG_FILE = "config.properties";
    private static final String DOWNLOAD_DIR_KEY = "download.directory";

    public static String getDownloadDirectory() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
            return props.getProperty(DOWNLOAD_DIR_KEY);
        } catch (IOException e) {
            return null;
        }
    }

    public static void setDownloadDirectory(String path) {
        Properties props = new Properties();
        try {
            // load existing properties if file exists
            File file = new File(CONFIG_FILE);
            if (file.exists()) {
                try (FileInputStream fis = new FileInputStream(file)) {
                    props.load(fis);
                }
            }
            props.setProperty(DOWNLOAD_DIR_KEY, path);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                props.store(fos, "Secure File Vault Settings");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
