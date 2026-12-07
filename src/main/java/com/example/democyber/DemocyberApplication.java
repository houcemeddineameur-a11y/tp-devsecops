package com.example.democyber;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemocyberApplication {

    // TP2 - Étape 2 : FAUX secret injecté volontairement pour tester Gitleaks
    // private static final String GITHUB_TOKEN = "ghp_1234567890abcdef1234567890abcdef1234";

    public static void main(String[] args) {
        SpringApplication.run(DemocyberApplication.class, args);
    }

    // Répond sur http://localhost:8080/
    @GetMapping("/")
    public String hello() {
        return "Bonjour depuis democyber Spring Boot !";
    }
}
