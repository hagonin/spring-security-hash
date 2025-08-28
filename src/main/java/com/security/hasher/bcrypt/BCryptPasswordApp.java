package com.security.hasher.bcrypt;

import java.util.Arrays;
import java.util.List;

public class BCryptPasswordApp {
    
    public static void main(String[] args) {
        System.out.println("=== BCrypt Password Hashing Application ===");
        System.out.println("BCrypt is non-deterministic and includes salt automatically");
        System.out.println();
        
        BCryptPasswordService bcryptService = new BCryptPasswordService();
        
        // Demonstrate BCrypt with "toto" as requested
        bcryptService.demonstrateBCrypt("toto");
        
        // Additional examples
        List<String> sampleInputs = Arrays.asList("password123", "hello", "José");
        System.out.println("=== Additional BCrypt Examples ===");
        for (String input : sampleInputs) {
            bcryptService.demonstrateBCrypt(input);
        }
        
        // Process command line arguments if provided
        if (args.length > 0) {
            bcryptService.processCommandLineInputs(args);
        }
        
        System.out.println();
        System.out.println("=== BCrypt Security Best Practices ===");
        System.out.println("✓ Non-deterministic: Different hashes for same input (due to random salt)");
        System.out.println("✓ Built-in salt: No need to manage salts separately");
        System.out.println("✓ Cost factor " + bcryptService.getCostFactor() + ": Strong protection against brute force");
        System.out.println("✓ Always use matches(): Never compare hash strings directly");
        System.out.println("✓ Never log passwords: Keep plaintext passwords secure");
        System.out.println();
        System.out.println("Usage: java BCryptPasswordApp [password1] [password2] ...");
    }
}