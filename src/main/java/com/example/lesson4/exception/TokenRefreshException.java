package com.example.lesson4.exception;

public class TokenRefreshException extends RuntimeException {
    public TokenRefreshException(String message, String s) {
        super(message);
    }
}
