package com.spring.BlogApp.service.users;

import com.spring.BlogApp.dto.UserRequestDTO;
import com.spring.BlogApp.dto.UserResponseDTO;

import java.util.List;

public interface IUserService {


    UserResponseDTO createUser(UserRequestDTO userRequestDTO);
    UserResponseDTO getUserById(int userId);
    List<UserResponseDTO> getAllUsers();
}
