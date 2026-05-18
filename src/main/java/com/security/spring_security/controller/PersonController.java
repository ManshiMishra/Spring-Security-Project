package com.security.spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.spring_security.entity.Person;
import com.security.spring_security.service.PersonService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/person")
public class PersonController {
    
    private PersonService pService;

    private final PasswordEncoder passwordEncoder;

    public PersonController(PasswordEncoder passEncoder, PersonService personService){
        this.pService=personService;
        this.passwordEncoder=passEncoder;
    }

    @PostMapping("addPerson")
    public ResponseEntity<String> postAddPerson(@RequestBody Person entity) {
        try {
            entity.setPersonPassword(passwordEncoder.encode(entity.getPersonPassword()));
            pService.addNewPerson(entity);
            return ResponseEntity.ok().body(entity.getName()+" Added!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid data entered");
        }
    }
    
}
