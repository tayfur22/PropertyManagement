package com.propertymanagement.dto.response;

import com.propertymanagement.enums.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponseDTO {
    private Long id;
    private String fullName;
    private String email;
    private UserRole role;
    private String phone;
    private String profileImage;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}