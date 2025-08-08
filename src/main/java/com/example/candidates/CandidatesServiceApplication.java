package com.example.candidates;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.example.candidates.config",
    "com.example.candidates.security",
    "com.example.candidates.controller",
    "com.example.candidates.service",
    "com.example.candidates.repository",
    "com.example.candidates.exception"
})
public class CandidatesServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CandidatesServiceApplication.class, args);
    }
}
