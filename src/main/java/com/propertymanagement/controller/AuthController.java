package com.propertymanagement.controller;

import com.propertymanagement.dto.request.AuthRequestDTO;
import com.propertymanagement.dto.request.UserRequestDTO;
import com.propertymanagement.dto.response.AuthResponseDTO;
import com.propertymanagement.dto.response.UserResponseDTO;
import com.propertymanagement.service.AuthService;
import com.propertymanagement.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> signUp(@Valid @RequestBody UserRequestDTO dto) {
        return ResponseEntity.ok(userService.createUser(dto));
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponseDTO> signIn(@Valid @RequestBody AuthRequestDTO request) {
        String token = authService.authenticate(request);
        return ResponseEntity.ok(new AuthResponseDTO(token));
    }
}