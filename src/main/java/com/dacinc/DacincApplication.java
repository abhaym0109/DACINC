package com.dacinc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DacincApplication {

    public static void main(String[] args) {
        SpringApplication.run(DacincApplication.class, args);
    }
}

