package com.security.spring_security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.security.spring_security.entity.Person;
import com.security.spring_security.repository.PersonRepo;

public class CustomUserDetailsService implements UserDetailsService{

    @Autowired
    private PersonRepo personRepo;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Person person=personRepo.findByEmail(email);
        if(person==null){
            throw new RuntimeException("User Doesn't exist!");
        }

        return new UserDetailsCreation(person);
    }

}
