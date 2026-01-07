package org.example.timeflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TimeFlowApplication {

    public static void main(String[] args) {
        SpringApplication.run(TimeFlowApplication.class, args);
    }

}
