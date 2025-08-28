package com.security.hasher;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NameHasherService {
    
    public String hashName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return null;
        }
        
        try {
            return getHash(name);
        } catch (RuntimeException e) {
            throw e;
        }
    }
    
    
    
    public void processAndPrintHash(String name) {
        String hash = hashName(name);
        if (hash != null) {
            System.out.println(name + " -> " + hash);
        } else {
            String displayName = (name == null) ? "null" : "\"" + name + "\"";
            System.out.println("Skipping empty or blank name: " + displayName);
        }
    }

    public static String getHash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            String hex = HexFormat.of().formatHex(hash);
            return hex;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }

    public Map<String, String> hashAllNames(List<String> names) {
        if (names == null) {
            return Map.of();
        }
        return names.stream()
            .filter(n -> n != null && !n.trim().isEmpty())
            .collect(Collectors.toMap(
                n -> n,
                NameHasherService::getHash,
                (existing, replacement) -> existing,
                java.util.LinkedHashMap::new
            ));
    }

    public void printAllNameHashes(List<String> names) {
        Map<String, String> result = hashAllNames(names);
        result.forEach((n, h) -> System.out.println(n + " -> " + h));

        if (names == null) {
            return;
        }
        names.stream()
            .filter(n -> n == null || n.trim().isEmpty())
            .forEach(n -> {
                String displayName = (n == null) ? "null" : "\"" + n + "\"";
                System.out.println("Skipping empty or blank name: " + displayName);
            });
    }
}