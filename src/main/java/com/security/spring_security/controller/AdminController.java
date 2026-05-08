package com.security.spring_security.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.spring_security.interfaces.AdminInterface;

@RestController
@RequestMapping("/admin")
public class AdminController {
    
    private final AdminInterface adminService;

    public AdminController(AdminInterface adminService) { 
        this.adminService = adminService; 
    }

    @GetMapping("/users")
    public ResponseEntity<List<String>> users() { 
        return ResponseEntity.ok(adminService.getAllUsers()); 
    }

    @GetMapping("/status")
    public ResponseEntity<String> status() { 
        return ResponseEntity.ok(adminService.getSystemStatus()); 
    }

    @PostMapping("/notice")
    public ResponseEntity<String> postNotice(@RequestBody String notice) {
        return ResponseEntity.ok(adminService.createSystemNotice(notice));
    }
}
