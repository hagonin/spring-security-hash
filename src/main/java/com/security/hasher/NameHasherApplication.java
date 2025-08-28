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
    }
}