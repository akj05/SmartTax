
package com.smarttax.smarttax.controller;

import com.smarttax.smarttax.dto.LoginRequest;
import com.smarttax.smarttax.dto.LoginResponse;
import com.smarttax.smarttax.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}
