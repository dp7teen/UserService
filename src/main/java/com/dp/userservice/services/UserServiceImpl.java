package com.dp.userservice.services;

import com.dp.userservice.exceptions.InvalidTokenException;
import com.dp.userservice.exceptions.UserNotFoundException;
import com.dp.userservice.models.Token;
import com.dp.userservice.models.User;
import com.dp.userservice.repositories.TokenRepository;
import com.dp.userservice.repositories.UserRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final TokenRepository tokenRepository;

    public UserServiceImpl(UserRepository userRepository,
                           BCryptPasswordEncoder bCryptPasswordEncoder,
                           TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    public User signup(String name, String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isPresent()) {
            throw new RuntimeException("User already exists");
            //redirect to login
        }
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(bCryptPasswordEncoder.encode(password));
        user.setRole(new ArrayList<>());
        return userRepository.save(user);
    }

    @Override
    public Token login(String email, String password) throws UserNotFoundException {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isEmpty()) {
            throw new UserNotFoundException("User with email: "+email+" does not exist");
        }
        User user = optionalUser.get();
        if (!bCryptPasswordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        Token token = new Token();
        token.setUser(user);
        token.setToken(RandomStringUtils.randomAlphanumeric(128));
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime expiry = now.plusDays(30);
        Date expiryDate = Date.from(expiry.atZone(ZoneId.systemDefault()).toInstant());
        token.setExpiryDate(expiryDate);
        return tokenRepository.save(token);
    }

    @Override
    public void logout(String token) throws InvalidTokenException {
        Optional<Token> optionalToken = tokenRepository.findByTokenAndDeletedEquals(token, false);
        if (optionalToken.isEmpty()) {
            throw new InvalidTokenException("Invalid token");
        }
        Token token1 = optionalToken.get();
        token1.setDeleted(true);
        tokenRepository.save(token1);
    }

    @Override
    public User validateToken(String token) throws InvalidTokenException {
        Optional<Token> optionalToken = tokenRepository
                .findByTokenAndDeletedEqualsAndExpiryDateGreaterThan(
                        token, false, new Date()
                );

        if (optionalToken.isEmpty()) {
            throw new InvalidTokenException("Invalid token");
        }
        return optionalToken.get().getUser();
    }
}
