package com.security.spring_security.config;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.security.spring_security.entity.Student;

public class UserDetailsCreation implements UserDetails{

    private String username;
    private String password;
    List<GrantedAuthority>authorities;

    public UserDetailsCreation(Student student){
        this.username=student.getName();
        this.password=student.getStudentPassword();
        String[] ls=student.getRole().split(",");
        List<GrantedAuthority>grantedAuthorities=new ArrayList<>();
        for (String roles : ls) {
            SimpleGrantedAuthority sga=new SimpleGrantedAuthority(roles);
            grantedAuthorities.add(sga);

        }
        this.authorities=grantedAuthorities;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        throw new UnsupportedOperationException("Unimplemented method 'getAuthorities'");
    }

    @Override
    public @Nullable String getPassword() {
        throw new UnsupportedOperationException("Unimplemented method 'getPassword'");
    }

    @Override
    public String getUsername() {
        throw new UnsupportedOperationException("Unimplemented method 'getUsername'");
    }

}
