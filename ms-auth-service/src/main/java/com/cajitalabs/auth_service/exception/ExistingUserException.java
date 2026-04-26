package com.cajitalabs.auth_service.exception;

public class ExistingUserException extends RuntimeException{
    public ExistingUserException(String username) {
        super("Username already in use");
    }
}
