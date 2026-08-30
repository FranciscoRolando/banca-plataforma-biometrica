package com.banca.biometrics.web.dto;

public class AuthResponse {

    private final String token;
    private final String username;
    private final long expiresIn;

    public AuthResponse(String token, String username, long expiresIn) {
        this.token = token;
        this.username = username;
        this.expiresIn = expiresIn;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public long getExpiresIn() {
        return expiresIn;
    }
}