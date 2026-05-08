package com.security.spring_security.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.spring_security.interfaces.PublicInterface;

@RestController
@RequestMapping("/public")
public class PublicController {
    
    private final PublicInterface publicService;

    public PublicController(PublicInterface publicService) { 
        this.publicService = publicService; 
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome() { 
        return ResponseEntity.ok(publicService.getWelcomeMessage()); 
    }

    @GetMapping("/contact")
    public ResponseEntity<List<String>> contact() { 
        return ResponseEntity.ok(publicService.getContactDetails()); 
    }

    @PostMapping("/inquiry")
    public ResponseEntity<String> inquire(@RequestBody String msg) {
        return ResponseEntity.ok(publicService.submitInquiry(msg));
    }
}
