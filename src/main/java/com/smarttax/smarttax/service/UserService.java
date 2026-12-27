
package com.smarttax.smarttax.service;

import com.smarttax.smarttax.dto.RegisterRequest;
import com.smarttax.smarttax.dto.UserResponse;
import com.smarttax.smarttax.entity.User;
import com.smarttax.smarttax.exception.EmailAlreadyExistsException;
import com.smarttax.smarttax.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterRequest request) {

        // Check whether email already exists
        if (userRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(
                    "Email already exists"
            );
        }

        // Create new user
        User user = new User();

        user.setFullName(request.fullName());
        user.setEmail(request.email());

        // Hash password using BCrypt
        user.setPasswordHash(
                passwordEncoder.encode(request.password())
        );

        // Save user in database
        User savedUser = userRepository.save(user);

        // Return safe response
        return new UserResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getCreatedAt()
        );
    }
}
