package com.fintech.fintech.errors;

public class PasswordsDoesNotMatch extends RuntimeException{
    public PasswordsDoesNotMatch(String message){
        super(message);
    }
}
