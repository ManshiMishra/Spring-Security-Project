package com.security.spring_security;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.security.spring_security.entity.Person;
import com.security.spring_security.repository.PersonRepo;

@Component
public class AdminInitializer
        implements CommandLineRunner {

    @Autowired
    private PersonRepo personRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if(personRepo.count() == 0){

            Person admin = new Person();

            admin.setName("Super Admin");

            admin.setEmail("admin@gmail.com");

            admin.setPersonPassword(
                    passwordEncoder.encode(
                            "admin@manshi"));

            admin.setRole("ADMIN");

            personRepo.save(admin);

            System.out.println(
                    "Default admin created");
        }
    }
}