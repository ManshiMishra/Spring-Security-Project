package com.security.spring_security.interfaces;

import java.util.List;

public interface PublicInterface {
    String getWelcomeMessage();
    List<String> getContactDetails();
    String submitInquiry(String message);
}
