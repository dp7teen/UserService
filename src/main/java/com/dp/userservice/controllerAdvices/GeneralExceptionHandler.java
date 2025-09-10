package com.dp.userservice.controllerAdvices;

import com.dp.userservice.dtos.ExceptionDto;
import com.dp.userservice.exceptions.InvalidTokenException;
import com.dp.userservice.exceptions.UserAreadyExistsException;
import com.dp.userservice.exceptions.UserNotFoundException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GeneralExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ExceptionDto handleUserNotFoundException(UserNotFoundException ex) {
        ExceptionDto exceptionDto = new ExceptionDto();
        exceptionDto.setMessage(ex.getMessage());
        return exceptionDto;
    }

    @ExceptionHandler(UserAreadyExistsException.class)
    public ExceptionDto handleUserAlreadyExistsException(UserAreadyExistsException ex) {
        ExceptionDto exceptionDto = new ExceptionDto();
        exceptionDto.setMessage(ex.getMessage());
        return exceptionDto;
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ExceptionDto handleInvalidTokenException(InvalidTokenException ex) {
        ExceptionDto exceptionDto = new ExceptionDto();
        exceptionDto.setMessage(ex.getMessage());
        return exceptionDto;
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ExceptionDto handleUsernameNotFoundException(UsernameNotFoundException ex) {
        ExceptionDto exceptionDto = new ExceptionDto();
        exceptionDto.setMessage(ex.getMessage());
        return exceptionDto;
    }

    public ExceptionDto handleException(Exception ex) {
        ExceptionDto exceptionDto = new ExceptionDto();
        exceptionDto.setMessage("Something went wrong : " + ex.getMessage());
        return exceptionDto;
    }
}
