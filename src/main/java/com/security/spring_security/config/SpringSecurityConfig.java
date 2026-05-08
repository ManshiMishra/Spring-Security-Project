package com.security.spring_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig {
    @Bean
    public PasswordEncoder getCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
    /*In memory role created */
        // UserDetails admin = User.builder().username("manshi")
        //         .password(getCryptPasswordEncoder().encode("manshi123"))
        //         .roles("ADMIN")
        //         .build();

        // UserDetails users = User.builder().username("aditya")
        //         .password(getCryptPasswordEncoder().encode("adi12345"))
        //         .roles("USER")
        //         .build();
        
        // return new InMemoryUserDetailsManager(admin,users);

    /*Take role input from user and store in db */
        return new CustomUserDetailsService();
    }

    @Bean
    public SecurityFilterChain getSecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
        
            // Disabling CSRF (for non-browser clients/stateless APIs)
            httpSecurity.csrf(csrf -> csrf.disable())
            // Defining authorization rules
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/public/**", "/faculty/welcome").permitAll()
                .requestMatchers("/faculty/**").hasAnyRole("USER","ADMIN")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults());

        return httpSecurity.build();
    }
}
