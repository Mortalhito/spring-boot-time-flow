package org.example.timeflow.dto;

import lombok.Data;

@Data
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private String username;

    public JwtResponse(String token) {
        this.token = token;
    }

    public JwtResponse(String token, String username) {
        this.token = token;
        this.username = username;
    }
}