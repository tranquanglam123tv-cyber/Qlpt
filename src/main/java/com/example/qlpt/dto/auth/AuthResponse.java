package com.example.qlpt.dto.auth;

public class AuthResponse {

    private String token;
    private String type = "Bearer";

    // Constructor không tham số
    public AuthResponse() {
    }

    // Constructor 1 tham số (cho login)
    public AuthResponse(String token) {
        this.token = token;
    }

    // Constructor 2 tham số
    public AuthResponse(String token, String type) {
        this.token = token;
        this.type = type;
    }

    // Getter & Setter
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}