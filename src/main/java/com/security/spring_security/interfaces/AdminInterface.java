package com.security.spring_security.interfaces;

import java.util.List;

public interface AdminInterface {
    List<String> getAllUsers();
    String getSystemStatus();
    String createSystemNotice(String notice);
}
