package com.security.spring_security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.security.spring_security.entity.Student;
import com.security.spring_security.repository.StrudentRepo;

public class CustomUserDetailsService implements UserDetailsService{

    @Autowired
    private StrudentRepo strudentRepo;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Student student=strudentRepo.findByEmail(email);
        if(student==null){
            throw new RuntimeException("User Doesn't exist!");
        }

        return new UserDetailsCreation(student);
    }

}
