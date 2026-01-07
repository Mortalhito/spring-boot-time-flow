package org.example.timeflow.client;

import org.example.timeflow.dto.ApiResponse;
import org.example.timeflow.dto.EmailServiceRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 调用 email-service 的客户端
 */
@FeignClient(name = "email-service", url = "${email.service.url}")
public interface EmailServiceClient {
    @PostMapping("/email-service/api/email/send")
    ApiResponse<String> sendEmail(@RequestBody EmailServiceRequest emailServiceRequest);
}