package org.example.timeflow.dto;

import lombok.Data;

@Data
public class VerifyEmailCodeRequest {
    private String email;
    private EmailCodeScene scene;
    private String code;
}
