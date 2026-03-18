package com.ibm.loginapp.exception;

public class EmailUpdateNotAllowedException extends RuntimeException {
    public EmailUpdateNotAllowedException(String message) {
        super(message);
    }
}