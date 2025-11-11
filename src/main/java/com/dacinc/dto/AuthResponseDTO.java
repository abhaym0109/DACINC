package com.dacinc.dto;

public class AuthResponseDTO {
    
    private String token;
    private String type = "Bearer";
    
    // Constructors
    public AuthResponseDTO() {
    }
    
    public AuthResponseDTO(String token) {
        this.token = token;
    }
    
    // Getters and Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
}

