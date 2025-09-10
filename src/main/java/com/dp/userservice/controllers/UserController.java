package com.dp.userservice.controllers;

import com.dp.userservice.dtos.LoginRequestDto;
import com.dp.userservice.dtos.TokenDto;
import com.dp.userservice.dtos.UserDto;
import com.dp.userservice.dtos.UserRequestDto;
import com.dp.userservice.exceptions.InvalidTokenException;
import com.dp.userservice.exceptions.UserNotFoundException;
import com.dp.userservice.models.Token;
import com.dp.userservice.models.User;
import com.dp.userservice.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public UserDto signup(@RequestBody UserRequestDto userRequestDto) {
        User user = userService.signup(
                userRequestDto.getName(),
                userRequestDto.getEmail(),
                userRequestDto.getPassword()
        );
        return UserDto.from(user);
    }

    @PostMapping("/login")
    public TokenDto login(@RequestBody LoginRequestDto loginRequestDto) throws UserNotFoundException {
        Token token = userService.login(
                loginRequestDto.getEmail(),
                loginRequestDto.getPassword()
        );
        return TokenDto.from(token);
    }

    @PostMapping("/logout/{token}")
    public void logout(@PathVariable String token) throws InvalidTokenException {
        userService.logout(token);
    }

    @GetMapping("/validate/{token}")
    public UserDto validateToken(@PathVariable String token) throws InvalidTokenException {
        User user = userService.validateToken(token);
        return UserDto.from(user);
    }
}
