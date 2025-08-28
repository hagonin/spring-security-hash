package com.security.hasher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class NameHasherApplication implements CommandLineRunner {
    
    @Autowired
    private NameHasherService nameHasherService;
    
    @Autowired
    private BCryptService bCryptService;
    
    public static void main(String[] args) {
        SpringApplication.run(NameHasherApplication.class, args);
    }
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Spring Security SHA-256 Name Hasher ===");
        System.out.println();
        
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
        
        nameHasherService.printAllNameHashes(names);
        
        System.out.println();
        System.out.println("Demonstrating consistency - hashing 'John' multiple times:");
        String testName = "John";
        for (int i = 1; i <= 3; i++) {
            String hash = nameHasherService.hashName(testName);
            System.out.println("Attempt " + i + ": " + testName + " -> " + hash);
        }
        
        System.out.println();
        System.out.println("=== BCrypt Password Hashing Demonstration ===");
        System.out.println("BCrypt is non-deterministic and includes salt automatically");
        System.out.println();
        
        bCryptService.demonstrateBCrypt("toto");
        
        List<String> sampleInputs = Arrays.asList("password123", "hello", "José");
        System.out.println("=== Additional BCrypt Examples ===");
        for (String input : sampleInputs) {
            bCryptService.demonstrateBCrypt(input);
        }
        
        if (args.length > 0) {
            bCryptService.processCommandLineInputs(args);
        }
        
        System.out.println();
        System.out.println("=== Security Best Practices Summary ===");
        System.out.println("✓ SHA-256: Deterministic, good for data integrity");
        System.out.println("✓ BCrypt: Non-deterministic, ideal for passwords");
        System.out.println("✓ Always use matches() for BCrypt verification");
        System.out.println("✓ Never log plain passwords");
        System.out.println("✓ Cost factor " + bCryptService.getCostFactor() + " provides strong security");
    }
}