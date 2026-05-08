package com.security.spring_security.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.security.spring_security.interfaces.AdminInterface;

@Service
public class AdminServiceImpl implements AdminInterface {
    @Override
    public List<String> getAllUsers() { return List.of("User1", "User2", "User3"); }
    
    @Override
    public String getSystemStatus() { return "System is Healthy - 99.9% Uptime"; }

    @Override
    public String createSystemNotice(String notice) { return "Notice published: " + notice; }
}