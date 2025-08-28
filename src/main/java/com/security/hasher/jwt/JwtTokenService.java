package com.security.hasher.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SecurityException;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class JwtTokenService {
    
    private final String DEFAULT_SECRET = "mySecretKey12345678901234567890123456"; // 32+ characters for 256+ bits
    
    public SecretKey getSecretKey(String secret) {
        // Ensure the secret is at least 32 bytes (256 bits) for security
        String paddedSecret = secret;
        while (paddedSecret.getBytes(StandardCharsets.UTF_8).length < 32) {
            paddedSecret += paddedSecret;
        }
        // Truncate if too long to keep it manageable
        if (paddedSecret.length() > 64) {
            paddedSecret = paddedSecret.substring(0, 64);
        }
        return Keys.hmacShaKeyFor(paddedSecret.getBytes(StandardCharsets.UTF_8));
    }
    
    public String createJwtToken(String subject, String secret) {
        SecretKey key = getSecretKey(secret);
        
        return Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hour
                .signWith(key)
                .compact();
    }
    
    public boolean validateJwtToken(String token, String secret) {
        try {
            SecretKey key = getSecretKey(secret);
            Jws<Claims> claimsJws = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            
            return true;
        } catch (SecurityException | MalformedJwtException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Claims extractClaims(String token, String secret) {
        try {
            SecretKey key = getSecretKey(secret);
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            return null;
        }
    }
    
    public void validateTokensWithSecret(List<String> tokens, String secret) {
        System.out.println("=== Validating JWT Tokens with Secret: \"" + secret + "\" ===");
        System.out.println();
        
        for (int i = 0; i < tokens.size(); i++) {
            String token = tokens.get(i);
            boolean isValid = validateJwtToken(token, secret);
            System.out.println("Token " + (i + 1) + ": " + (isValid ? "VALID ✓" : "INVALID ✗"));
            System.out.println("Token: " + token.substring(0, Math.min(50, token.length())) + "...");
            System.out.println();
        }
        System.out.println("----------------------------------------");
    }
    
    public void analyzeJwtToken(String token, List<String> secretsToTry) {
        System.out.println("=== JWT Token Analysis ===");
        System.out.println("Token: " + token.substring(0, Math.min(50, token.length())) + "...");
        System.out.println();
        
        Claims validClaims = null;
        String validSecret = null;
        
        for (String secret : secretsToTry) {
            Claims claims = extractClaims(token, secret);
            if (claims != null) {
                validClaims = claims;
                validSecret = secret;
                break;
            }
        }
        
        if (validClaims != null) {
            System.out.println("✓ Token successfully validated with secret: \"" + validSecret + "\"");
            System.out.println();
            
            System.out.println("Subject Claim: " + validClaims.getSubject());
            System.out.println();
            
            System.out.println("All Claims Present:");
            for (Map.Entry<String, Object> entry : validClaims.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                
                if ("iat".equals(key) || "exp".equals(key)) {
                    Date date = new Date(((Number) value).longValue() * 1000);
                    System.out.println("  " + key + ": " + value + " (" + date + ")");
                } else {
                    System.out.println("  " + key + ": " + value);
                }
            }
        } else {
            System.out.println("✗ Token could not be validated with any of the provided secrets");
        }
        
        System.out.println();
        System.out.println("Secret Key Validation Results:");
        for (String secret : secretsToTry) {
            boolean isValid = validateJwtToken(token, secret);
            System.out.println("  Secret \"" + secret + "\": " + (isValid ? "VALID ✓" : "INVALID ✗"));
        }
        
        System.out.println("----------------------------------------");
    }
    
    public void demonstrateJwtCreationAndValidation() {
        System.out.println("=== JWT Creation and Validation Demo ===");
        System.out.println();
        
        String subject = "testUser";
        String token = createJwtToken(subject, DEFAULT_SECRET);
        
        System.out.println("Created JWT Token:");
        System.out.println(token);
        System.out.println();
        
        // Split JWT into its three parts
        String[] parts = token.split("\\.");
        System.out.println("JWT Parts:");
        System.out.println("1. Header (Algorithm & Type): " + parts[0]);
        System.out.println("2. Payload (Claims): " + parts[1]);  
        System.out.println("3. Signature (Verification): " + parts[2]);
        System.out.println();
        
        boolean isValid = validateJwtToken(token, DEFAULT_SECRET);
        System.out.println("Token validation with correct secret: " + (isValid ? "VALID ✓" : "INVALID ✗"));
        
        boolean isInvalidWithWrongSecret = validateJwtToken(token, "wrongSecret");
        System.out.println("Token validation with wrong secret: " + (isInvalidWithWrongSecret ? "VALID ✓" : "INVALID ✗"));
        
        Claims claims = extractClaims(token, DEFAULT_SECRET);
        if (claims != null) {
            System.out.println();
            System.out.println("Extracted Claims:");
            System.out.println("  Subject: " + claims.getSubject());
            System.out.println("  Issued At: " + new Date(claims.getIssuedAt().getTime()));
            System.out.println("  Expires At: " + new Date(claims.getExpiration().getTime()));
        }
        
        System.out.println("----------------------------------------");
    }
}