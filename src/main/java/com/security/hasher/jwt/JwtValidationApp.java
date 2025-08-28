package com.security.hasher.jwt;

import java.util.Arrays;
import java.util.List;

public class JwtValidationApp {
    
    public static void main(String[] args) {
        System.out.println("=== JWT Token Understanding and Validation Application ===");
        System.out.println();
        
        JwtTokenService jwtService = new JwtTokenService();
        
        // Part 1: Demonstrate JWT structure
        jwtService.demonstrateJwtCreationAndValidation();
        System.out.println();
        
        // Part 2: Test token validation with different secrets
        testTokenValidation(jwtService);
        
        // Part 3: Analyze JWT claims with multiple secrets
        analyzeJwtClaims(jwtService);
        
        System.out.println("\n=== Ready for Your Handout Data ===");
        System.out.println("To use with your actual tokens and secrets:");
        System.out.println("1. Replace testTokens array with the 4 JWT strings from your handout");
        System.out.println("2. Replace secretsToTry array with the secret keys from your handout");
        System.out.println("3. Replace sampleJwt with the specific JWT you need to analyze");
        System.out.println("4. Run: mvn exec:java -Dexec.mainClass=\"com.security.hasher.jwt.JwtValidationApp\"");
    }
    
    private static void testTokenValidation(JwtTokenService jwtService) {
        System.out.println("=== Testing Token Validation ===");
        
        // Sample tokens for testing (replace with your handout tokens)
        List<String> testTokens = Arrays.asList(
            jwtService.createJwtToken("user1", "secret1"),
            jwtService.createJwtToken("user2", "secret2"), 
            jwtService.createJwtToken("user3", "secret3"),
            "invalid.token.format" // Invalid token
        );
        
        // Test with a specific secret
        String testSecret = "secret1"; // This will be auto-padded to meet security requirements
        jwtService.validateTokensWithSecret(testTokens, testSecret);
        System.out.println();
    }
    
    private static void analyzeJwtClaims(JwtTokenService jwtService) {
        System.out.println("=== JWT Claims Analysis ===");
        
        // Sample JWT for analysis (replace with your handout JWT)
        String analysisSecret = "analyzeSecret123456789012345678";
        String sampleJwt = jwtService.createJwtToken("analysisSubject", analysisSecret);
        
        // List of secrets to try (replace with actual secrets from your handout)
        List<String> secretsToTry = Arrays.asList(
            analysisSecret, // Correct secret
            "secret",
            "password", 
            "key123",
            "wrongSecret",
            "mySecretKey"
        );
        
        // Analyze the sample JWT
        jwtService.analyzeJwtToken(sampleJwt, secretsToTry);
        System.out.println();
        
        System.out.println("=== JWT Security Points ===");
        System.out.println("✓ Structure: header.payload.signature (3 parts separated by dots)");
        System.out.println("✓ Cryptographic: Signed with HMAC-SHA256 algorithm");
        System.out.println("✓ Stateless: Contains all necessary information");
        System.out.println("✓ Claims: Standard (sub, iat, exp) and custom claims supported");
        System.out.println("✓ Security: Secret key must be at least 256 bits");
    }
}