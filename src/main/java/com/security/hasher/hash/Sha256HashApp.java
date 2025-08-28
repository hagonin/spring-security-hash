package com.security.hasher.hash;

import java.util.Arrays;
import java.util.List;

public class Sha256HashApp {
    
    public static void main(String[] args) {
        System.out.println("=== SHA-256 Name Hashing Application ===");
        System.out.println();
        
        Sha256HashService hashService = new Sha256HashService();
        
        List<String> names = Arrays.asList(
            "John",
            "Sarah", 
            "José",
            "François", 
            "María",
            "Björn",
            "",
            "   ",
            null,
            "Anne-Marie",
            "O'Connor"
        );
        
        System.out.println("Processing names with SHA-256 hashing:");
        System.out.println("Format: name -> hash");
        System.out.println("----------------------------------------");
        
        hashService.printAllNameHashes(names);
        
        System.out.println();
        System.out.println("Demonstrating consistency - hashing 'John' multiple times:");
        String testName = "John";
        for (int i = 1; i <= 3; i++) {
            String hash = hashService.hashName(testName);
            System.out.println("Attempt " + i + ": " + testName + " -> " + hash);
        }
        
        System.out.println();
        System.out.println("=== Key Features ===");
        System.out.println("✓ Deterministic: Same input always produces same hash");
        System.out.println("✓ UTF-8 Support: Handles special characters and accents");
        System.out.println("✓ Edge Cases: Skips empty, blank, or null names");
        System.out.println("✓ Data Integrity: Perfect for verifying data hasn't changed");
    }
}