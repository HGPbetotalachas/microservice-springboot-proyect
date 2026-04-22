package com.cajitalabs.auth_service.service;

import com.cajitalabs.auth_service.dto.UserRequestDTO;
import com.cajitalabs.auth_service.dto.UserResponseDTO;
import com.cajitalabs.auth_service.entity.User;
import com.cajitalabs.auth_service.exception.ExistingUserException;
import com.cajitalabs.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO){
        if (userRepository.findByUsername(userRequestDTO.getUsername()).isEmpty()) {

            User user = User.builder()
                    .username(userRequestDTO.getUsername())
                    .password(passwordEncoder.encode(userRequestDTO.getPassword()))
                    .role(userRequestDTO.getRole())
                    .build();

            userRepository.save(user);
            return new UserResponseDTO("User Created, you can login now");
        }
        throw new ExistingUserException(userRequestDTO.getUsername());
    }
}
