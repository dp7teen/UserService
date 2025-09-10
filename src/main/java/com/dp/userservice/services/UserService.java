package com.dp.userservice.services;

import com.dp.userservice.exceptions.InvalidTokenException;
import com.dp.userservice.exceptions.UserNotFoundException;
import com.dp.userservice.models.Token;
import com.dp.userservice.models.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    User signup(String name, String email, String password);
    Token login(String email, String password) throws UserNotFoundException;
    void logout(String token) throws InvalidTokenException;
    User validateToken(String token) throws InvalidTokenException;
}
