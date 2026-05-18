package com.security.spring_security.config;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.security.spring_security.entity.Person;

public class UserDetailsCreation implements UserDetails{

    private String username;
    private String password;
    List<GrantedAuthority>authorities;

    public UserDetailsCreation(Person person){
        this.username=person.getEmail();
        this.password=person.getPersonPassword();
        String[] ls=person.getRole().split(",");
        List<GrantedAuthority>grantedAuthorities=new ArrayList<>();
        for (String roles : ls) {
            SimpleGrantedAuthority sga=new SimpleGrantedAuthority("ROLE_" + roles.trim());
            grantedAuthorities.add(sga);

        }
        this.authorities=grantedAuthorities;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

}
