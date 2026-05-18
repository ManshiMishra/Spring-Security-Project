package com.security.spring_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.security.spring_security.entity.Person;
import com.security.spring_security.repository.PersonRepo;

@Service
public class PersonService {
    @Autowired
    private PersonRepo stRepo;
    
    public String addNewPerson(Person ePerson){

        stRepo.save(ePerson);

        return "Person get added successfully!";

    }
}
