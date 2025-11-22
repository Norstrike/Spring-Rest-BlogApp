package com.spring.BlogApp.mapper;

import com.spring.BlogApp.dto.UserRequestDTO;
import com.spring.BlogApp.dto.UserResponseDTO;
import com.spring.BlogApp.model.Users;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {

    public static Users toUserEntity(UserRequestDTO userRequestDTO) {
        return Users.builder()
                .userName(userRequestDTO.getUserName())
                .email(userRequestDTO.getEmail())
                .password(userRequestDTO.getPassword())
                .build();
    }

    public static UserResponseDTO toUserResponseDTO(Users users) {
        return UserResponseDTO.builder()
                .userId(users.getUserId())
                .userName(users.getUsername())
                .email(users.getEmail())
                .createdAt(users.getCreatedAt())
                .updatedAt(users.getUpdatedAt())
                .build();
    }
}
