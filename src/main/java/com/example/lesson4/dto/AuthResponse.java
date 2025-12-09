package com.example.lesson4.dto;

import lombok.Data;

@Data
public class AuthResponse {

    String accessToken;
    String token;

    public AuthResponse(String accessToken, String token) {
    }
}
