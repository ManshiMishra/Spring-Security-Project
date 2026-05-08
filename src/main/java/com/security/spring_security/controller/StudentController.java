package com.security.spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.spring_security.entity.Student;
import com.security.spring_security.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/student")
public class StudentController {
    
    private StudentService stService;

    private final PasswordEncoder passwordEncoder;

    public StudentController(PasswordEncoder passEncoder, StudentService studentService){
        this.stService=studentService;
        this.passwordEncoder=passEncoder;
    }

    @PostMapping("addStudent")
    public ResponseEntity<String> postAddStudent(@RequestBody Student entity) {
        try {
            entity.setStudentPassword(passwordEncoder.encode(entity.getStudentPassword()));
            stService.addNewStudent(entity);
            return ResponseEntity.ok().body(entity.getName()+" Added!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid data entered");
        }
    }
    
}
