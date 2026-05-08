package com.security.spring_security.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.spring_security.interfaces.PublicInterface;

@Service
public class PublicServiceImpl implements PublicInterface {
    @Override
    public String getWelcomeMessage() { return "Welcome to our University Portal!"; }

    @Override
    public List<String> getContactDetails() { return List.of("Email: info@uni.com", "Phone: +12345"); }

    @Override
    public String submitInquiry(String message) { return "Inquiry received: " + message; }
}
