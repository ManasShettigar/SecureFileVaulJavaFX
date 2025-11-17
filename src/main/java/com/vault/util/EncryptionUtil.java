package com.vault.util;

import java.io.File;
import java.nio.file.Files;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class EncryptionUtil {
    private static final byte[] KEY = "MySecretKey12345".getBytes(); // 16 bytes for AES-128

    public static void encrypt(File input, File output) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(KEY, "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        byte[] inputBytes = Files.readAllBytes(input.toPath());
        byte[] out = cipher.doFinal(inputBytes);
        Files.write(output.toPath(), out);
    }

    public static void decrypt(File input, File output) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(KEY, "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, keySpec);
        byte[] inputBytes = Files.readAllBytes(input.toPath());
        byte[] out = cipher.doFinal(inputBytes);
        Files.write(output.toPath(), out);
    }
}
