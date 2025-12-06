package com.fintech.fintech.errors;

public class InsufficientFund extends RuntimeException {
    public InsufficientFund(String message) {
        super(message);
    }
}
