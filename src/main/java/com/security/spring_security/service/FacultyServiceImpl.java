package com.security.spring_security.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.spring_security.interfaces.FacultyInterface;

@Service
public class FacultyServiceImpl implements FacultyInterface {
    @Override
    public List<String> getAssignedCourses() { return List.of("CS101", "Advanced Java"); }

    @Override
    public String getFacultyProfile() { return "Profile: Dr. Smith, Senior Professor"; }

    @Override
    public String uploadGrade(String id, String grade) { return "Grade " + grade + " saved for student " + id; }
}
