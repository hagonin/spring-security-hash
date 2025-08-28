package com.security.hasher.web;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CookieController {
    
    @GetMapping("/get-cookie")
    public ResponseEntity<String> getCookie() {
        String cookieName = "myCookie";
        String cookieValue = "12345";
        
        ResponseCookie cookie = ResponseCookie.from(cookieName, cookieValue).build();
        
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Cookie set successfully");
    }
}