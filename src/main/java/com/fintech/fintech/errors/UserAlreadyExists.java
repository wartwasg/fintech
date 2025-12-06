package com.fintech.fintech.errors;

public class UserAlreadyExists extends RuntimeException {
        public UserAlreadyExists(String message){
                 super(message);
              }
}
