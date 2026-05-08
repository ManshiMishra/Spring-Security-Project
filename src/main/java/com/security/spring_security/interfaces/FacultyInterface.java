package com.security.spring_security.interfaces;

import java.util.List;

public interface FacultyInterface {
    List<String> getAssignedCourses();
    String getFacultyProfile();
    String uploadGrade(String studentId, String grade);
}
