package com.propertymanagement.service;

import com.propertymanagement.dto.request.AuthRequestDTO;
import com.propertymanagement.entity.User;

public interface AuthService {
    String authenticate(AuthRequestDTO authRequestDTO);
    User getUserByEmail(String email);
}
