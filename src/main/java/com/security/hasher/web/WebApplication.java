package com.security.hasher.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WebApplication {
    
    public static void main(String[] args) {
        System.out.println("=== Spring Security Web Application with Cookie Support ===");
        System.out.println("Starting web server...");
        System.out.println("Available endpoints:");
        System.out.println("  - GET http://localhost:8080/get-cookie - Sets a cookie in browser");
        System.out.println();
        
        SpringApplication.run(WebApplication.class, args);
        
        System.out.println("\nServer started successfully!");
        System.out.println("Test the cookie endpoint:");
        System.out.println("1. Browser: http://localhost:8080/get-cookie");
        System.out.println("2. Check Developer Tools > Application > Cookies");  
        System.out.println("3. Postman: GET request to same URL, check response headers");
    }
}