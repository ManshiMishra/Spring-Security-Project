package com.security.spring_security.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.security.spring_security.interfaces.FacultyInterface;

@RestController
@RequestMapping("/faculty")
public class FacultyController {
    
    private final FacultyInterface facultyService;

    public FacultyController(FacultyInterface facultyService) { 
        this.facultyService = facultyService; 
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome() { 
        return ResponseEntity.ok().body("Dear Faculty!, Welcome to our Dashboard.") ;
    }


    @GetMapping("/courses")
    public ResponseEntity<List<String>> courses() { 
        return ResponseEntity.ok(facultyService.getAssignedCourses()); 
    }

    @GetMapping("/profile")
    public ResponseEntity<String> profile() { 
        return ResponseEntity.ok(facultyService.getFacultyProfile()); 
    }

    @PostMapping("/grade")
    public ResponseEntity<String> saveGrade(@RequestParam String id, @RequestParam String grade) {
        return ResponseEntity.ok(facultyService.uploadGrade(id, grade));
    }
}
