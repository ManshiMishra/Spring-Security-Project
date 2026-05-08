package com.security.spring_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.security.spring_security.entity.Student;
import com.security.spring_security.repository.StrudentRepo;

@Service
public class StudentService {
    @Autowired
    private StrudentRepo stRepo;
    
    public String addNewStudent(Student eStudent){

        stRepo.save(eStudent);

        return "Student get added successfully!";

    }
}
