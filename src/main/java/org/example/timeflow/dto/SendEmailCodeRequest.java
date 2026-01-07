package org.example.timeflow.dto;

import lombok.Data;

@Data
public class SendEmailCodeRequest {
    private String toAddress;
    private EmailCodeScene scene;

    @Override
    public String toString() {
        return "SendEmailCodeRequest{" +
                "toAddress='" + toAddress + '\'' +
                ", scene=" + scene +
                '}';
    }
}
