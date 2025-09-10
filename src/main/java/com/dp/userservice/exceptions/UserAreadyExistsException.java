package com.dp.userservice.exceptions;

public class UserAreadyExistsException extends Exception {
    public UserAreadyExistsException(String message) {
        super(message);
    }
}
