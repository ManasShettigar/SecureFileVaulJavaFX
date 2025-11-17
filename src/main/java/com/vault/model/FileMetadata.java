package com.vault.model;

import java.time.LocalDateTime;

public class FileMetadata {
    private int id;
    private String name;
    private long size;
    private String hash;
    private String path;
    private LocalDateTime uploadedAt;

    public FileMetadata(String name, long size, String hash, String path) {
        this.name = name;
        this.size = size;
        this.hash = hash;
        this.path = path;
        this.uploadedAt = LocalDateTime.now();
    }

    public String getName() { return name; }
    public long getSize() { return size; }
    public String getHash() { return hash; }
    public String getPath() { return path; }
    public LocalDateTime getUploadedAt() { return uploadedAt; }
}
