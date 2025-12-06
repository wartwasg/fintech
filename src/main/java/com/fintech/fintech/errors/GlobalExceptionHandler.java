package com.fintech.fintech.errors;

import com.fintech.fintech.models.CustomResponseBody;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(InvalidPassword.class)
    public CustomResponseBody handleInvalidPassword(InvalidPassword e) {
        return new CustomResponseBody("No token given",e.getMessage(),"failed");
    }
    @ExceptionHandler(UserNotFound.class)
    public CustomResponseBody handleUserNotFound(UserNotFound e) {
        return new CustomResponseBody("No token given",e.getMessage(),"failed");
    }
    @ExceptionHandler(InvalidCredentials.class)
    public CustomResponseBody handleInvalidCredentials(InvalidCredentials e) {
        return new CustomResponseBody("No token given",e.getMessage(),"failed");
    }
    @ExceptionHandler(UserAlreadyExists.class)
    public CustomResponseBody handleUserAlreadyExists(UserAlreadyExists e) {
        return new CustomResponseBody("No given token",e.getMessage(),"failed");
    }
    @ExceptionHandler(PasswordsDoesNotMatch.class)
    public CustomResponseBody handlePasswordsDoesNotMatch(PasswordsDoesNotMatch e) {
        return new CustomResponseBody("No given token",e.getMessage(),"failed");
    }
    @ExceptionHandler(BadCredentialsException.class)
    public CustomResponseBody handleForbidden(BadCredentialsException e) {
        return new CustomResponseBody("invalid",e.getMessage(),"failed");
    }
    @ExceptionHandler(InsufficientFund.class)
    public CustomResponseBody handleInsufficientFund(InsufficientFund e) {
        return new CustomResponseBody("insufficientFund",e.getMessage(),"failed");
    }
    @ExceptionHandler(Exception.class)
    public CustomResponseBody handleException(Exception e) {
        return new CustomResponseBody("No token given",e.getMessage(),"failed");
    }
}
