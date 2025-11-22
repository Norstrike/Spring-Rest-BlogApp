package com.spring.BlogApp.controller.users;

import com.spring.BlogApp.dto.UserRequestDTO;
import com.spring.BlogApp.dto.UserResponseDTO;
import com.spring.BlogApp.model.ResponseModel;
import com.spring.BlogApp.service.users.IUserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final IUserService iUserService;

    public UserController(IUserService iUserService) {
        this.iUserService = iUserService;
    }

    @PostMapping
    public ResponseEntity<ResponseModel> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO userResponseDTO = iUserService.createUser(userRequestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ResponseModel.builder()
                        .message("User created successfully")
                        .status("success")
                        .data(userResponseDTO)
                        .build());
    }

    @GetMapping(value = "/{userId}")
    public ResponseEntity<ResponseModel> getUserById(@PathVariable() int userId) {
        UserResponseDTO userResponseDTO = iUserService.getUserById(userId);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("User fetched successfully")
                        .data(userResponseDTO)
                        .build());
    }


    @GetMapping()
    public ResponseEntity<ResponseModel> getAllUsers() {
        List<UserResponseDTO> usersList = iUserService.getAllUsers();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ResponseModel.builder()
                        .status("success")
                        .message("Users fetched successfully")
                        .data(usersList)
                        .build());
    }

}
