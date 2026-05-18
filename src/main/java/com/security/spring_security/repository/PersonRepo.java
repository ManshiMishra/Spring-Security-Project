package com.security.spring_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.spring_security.entity.Person;

@Repository
public interface PersonRepo extends JpaRepository<Person,Integer>{
    
    Person findByEmail(String email);

}
