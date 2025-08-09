package com.propertymanagement.mapper;

import com.propertymanagement.dto.request.UserRequestDTO;
import com.propertymanagement.dto.response.UserResponseDTO;
import com.propertymanagement.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequestDTO dto);
    UserResponseDTO toResponseDTO(User user);
}