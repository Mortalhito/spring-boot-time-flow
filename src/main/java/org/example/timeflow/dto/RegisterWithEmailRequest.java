package org.example.timeflow.dto;


import lombok.Data;

@Data
public class RegisterWithEmailRequest {
    private String username;
    private String password;
    private String email;
    private String code;
}