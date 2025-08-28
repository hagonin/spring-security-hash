package com.security.hasher.bcrypt;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BCryptPasswordService {
    
    private final BCryptPasswordEncoder passwordEncoder;
    private final int costFactor;
    
    public BCryptPasswordService() {
        this.costFactor = 12;
        this.passwordEncoder = new BCryptPasswordEncoder(costFactor);
    }
    
    public BCryptPasswordService(int costFactor) {
        this.costFactor = costFactor;
        this.passwordEncoder = new BCryptPasswordEncoder(costFactor);
    }
    
    public String encode(String plaintext) {
        if (plaintext == null) {
            return null;
        }
        return passwordEncoder.encode(plaintext);
    }
    
    public boolean matches(String plaintext, String hash) {
        if (plaintext == null || hash == null) {
            return false;
        }
        return passwordEncoder.matches(plaintext, hash);
    }
    
    public List<String> encodeMultipleTimes(String plaintext, int times) {
        List<String> hashes = new ArrayList<>();
        for (int i = 0; i < times; i++) {
            hashes.add(encode(plaintext));
        }
        return hashes;
    }
    
    public void demonstrateBCrypt(String input) {
        System.out.println("=== BCrypt Demonstration for: \"" + input + "\" ===");
        System.out.println("Cost factor: " + costFactor);
        System.out.println();
        
        System.out.println("Encoding \"" + input + "\" multiple times (non-deterministic):");
        List<String> hashes = encodeMultipleTimes(input, 3);
        
        for (int i = 0; i < hashes.size(); i++) {
            System.out.println("Hash " + (i + 1) + ": " + hashes.get(i));
        }
        
        System.out.println();
        System.out.println("Verifying all hashes match the original input:");
        for (int i = 0; i < hashes.size(); i++) {
            boolean isMatch = matches(input, hashes.get(i));
            System.out.println("Hash " + (i + 1) + " matches: " + isMatch);
        }
        
        System.out.println();
        System.out.println("Testing with wrong input (should be false):");
        boolean wrongMatch = matches("wrong_input", hashes.get(0));
        System.out.println("\"wrong_input\" matches hash 1: " + wrongMatch);
        
        System.out.println("----------------------------------------");
    }
    
    public void processCommandLineInputs(String[] inputs) {
        if (inputs == null || inputs.length == 0) {
            return;
        }
        
        System.out.println("=== Processing Command Line Arguments ===");
        for (String input : inputs) {
            if (input != null && !input.trim().isEmpty()) {
                String hash = encode(input);
                System.out.println("\"" + input + "\" -> " + hash);
            }
        }
        System.out.println("----------------------------------------");
    }
    
    public int getCostFactor() {
        return costFactor;
    }
}