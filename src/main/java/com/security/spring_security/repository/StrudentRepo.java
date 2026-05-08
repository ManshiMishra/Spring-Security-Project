package com.security.spring_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.spring_security.entity.Student;

@Repository
public interface StrudentRepo extends JpaRepository<Student,Integer>{
    
    Student findByEmail(String email);

}
