package org.example.timeflow.dto;

import lombok.Data;

@Data
public class EmailServiceRequest {
    private String toAddress;  // 与邮件服务匹配
    private String content;    // 与邮件服务匹配
}