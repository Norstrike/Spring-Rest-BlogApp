package com.spring.BlogApp.service.users;

import com.spring.BlogApp.dto.UserRequestDTO;
import com.spring.BlogApp.dto.UserResponseDTO;
import com.spring.BlogApp.exception.UserException;
import com.spring.BlogApp.mapper.UserMapper;
import com.spring.BlogApp.model.Role;
import com.spring.BlogApp.model.Users;
import com.spring.BlogApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@Slf4j
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        try {
            Users users = UserMapper.toUserEntity(userRequestDTO);
            users.setPassword(passwordEncoder.encode(users.getPassword()));

            // Assigning default role
            users.setRoles(Set.of(new Role(2, "USER")));
            Users userEntity = userRepository.save(users);

            return UserMapper.toUserResponseDTO(userEntity);
        } catch (DataIntegrityViolationException e) {
            log.error("Constraint violation: {}", e.getMessage());
            throw new UserException("User already exists or invalid data.");
        } catch (DataAccessException e) {
            log.error("Database error: {}", e.getMessage());
            throw new UserException("Failed to create user.");
        }
    }

    @Override
    public UserResponseDTO getUserById(int userId) {
        Users users = userRepository.findById(userId).orElseThrow(() -> {
            log.error("User with id {} not found", userId);
            return new UserException("User not found");
        });
        return UserMapper.toUserResponseDTO(users);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        try {
            List<Users> usersList = userRepository.findAll();
            return usersList
                    .stream()
                    .map(users -> UserMapper.toUserResponseDTO(users))
                    .toList();
        }  catch (DataAccessException e) {
            log.error("Error occurred while fetching all users: {}", e.getMessage());
            throw new UserException("Failed to fetch users");
        }
    }
}
