package com.vault.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:secure_vault.db";

    static {
        String sql = "CREATE TABLE IF NOT EXISTS files (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "name TEXT, " +
                     "size INTEGER, " +
                     "hash TEXT, " +
                     "path TEXT, " +
                     "uploaded_at DATETIME DEFAULT CURRENT_TIMESTAMP" +
                     ");";
        try (Connection c = DriverManager.getConnection(URL);
             Statement s = c.createStatement()) {
            s.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void saveFileMetadata(String name, long size, String hash, String path) throws SQLException {
        try (Connection c = DriverManager.getConnection(URL)) {
            String sql = "INSERT INTO files(name,size,hash,path) VALUES(?,?,?,?)";
            try (PreparedStatement p = c.prepareStatement(sql)) {
                p.setString(1, name);
                p.setLong(2, size);
                p.setString(3, hash);
                p.setString(4, path);
                p.executeUpdate();
            }
        }
    }
    
    public static List<FileMetadata> getAllFiles() {
        List<FileMetadata> files = new ArrayList<>();
        try (Connection c = DriverManager.getConnection(URL);
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT name, size, hash, path, uploaded_at FROM files ORDER BY uploaded_at DESC")) {

            while (rs.next()) {
                FileMetadata f = new FileMetadata(
                    rs.getString("name"),
                    rs.getLong("size"),
                    rs.getString("hash"),
                    rs.getString("path")
                );
                files.add(f);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return files;
    }
    
    public static void deleteFile(String name) throws SQLException {
        try (Connection c = DriverManager.getConnection(URL)) {
            String sql = "DELETE FROM files WHERE name = ?";
            try (PreparedStatement p = c.prepareStatement(sql)) {
                p.setString(1, name);
                p.executeUpdate();
            }
        }
    }

}
