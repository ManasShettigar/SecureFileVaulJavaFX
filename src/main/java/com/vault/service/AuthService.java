package com.vault.service;

import java.util.concurrent.CompletableFuture;

public class AuthService {
    public CompletableFuture<Boolean> login(String username, String password) {
        return CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(700); } catch (InterruptedException ignored) {}
            // simple mock: admin / password123
            return "admin".equals(username) && "password123".equals(password);
        });
    }
}
