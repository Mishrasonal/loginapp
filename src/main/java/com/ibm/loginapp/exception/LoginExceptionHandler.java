package com.ibm.loginapp.exception;

import com.ibm.loginapp.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class LoginExceptionHandler {

    private <T> ApiResponse<T> buildResponse(String message, boolean success) {
        return ApiResponse.<T>builder()
                .success(success)
                .message(message)
                .timestamp(LocalDateTime.now())
                .build();
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleUserNotFound(UserNotFoundException ex) {
        ApiResponse<?> response = buildResponse(ex.getMessage(), false);
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);  
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiResponse<?>> handleInvalidCredentials(InvalidCredentialsException ex) {
        ApiResponse<?> response = buildResponse(ex.getMessage(), false);
        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED); 
    }

    @ExceptionHandler(EmailUpdateNotAllowedException.class)
    public ResponseEntity<ApiResponse<?>> handleEmailUpdateNotAllowed(EmailUpdateNotAllowedException ex) {
        ApiResponse<?> response = buildResponse(ex.getMessage(), false);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);  
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGeneralException(Exception ex) {
        ApiResponse<?> response = buildResponse("Internal server error: " + ex.getMessage(), false);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR); 
    }
}