package com.ibm.loginapp.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.loginapp.entity.User;
import com.ibm.loginapp.response.ApiResponse;
import com.ibm.loginapp.service.LoginService;

@RestController
@RequestMapping("/api")

public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/registerUser")
    public ResponseEntity<ApiResponse<User>> registerUser(@RequestBody User user) {
        loginService.registerUser(user);

        return ResponseEntity.ok(
                ApiResponse.<User>builder()
                        .success(true)
                        .message("User registered successfully")
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @PostMapping("/validateUser")
    public ResponseEntity<ApiResponse<String>> validateUser(
            @RequestParam String emailId,
            @RequestParam String password) {

        loginService.validateUser(emailId, password);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message("Login successful")
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @PutMapping("/updateUser")
    public ResponseEntity<ApiResponse<User>> updateUser(@RequestBody User user) {
        loginService.updateUser(user);

        return ResponseEntity.ok(
                ApiResponse.<User>builder()
                        .success(true)
                        .message("User updated successfully")
                        .timestamp(LocalDateTime.now())
                        .build());
    }

    @DeleteMapping("/deleteUser")
    public ResponseEntity<ApiResponse<String>> deleteUserByEmail(@RequestParam String emailId) {
        loginService.deleteUserByEmail(emailId);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message("User deleted successfully")
                        .timestamp(LocalDateTime.now())
                        .build());
    }
}
