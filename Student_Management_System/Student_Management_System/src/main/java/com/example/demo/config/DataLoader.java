package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.service.PolicyService;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private PolicyService policyService;

    @Override
    public void run(String... args) throws Exception {
        // No sample data loaded by default; start with an empty policies table.

        System.out.println("✅ Application ready. Starting with an empty policy database.");
        System.out.println("🖥️  Web Interface available at: http://localhost:8080/policies");
        System.out.println("🔌 REST API endpoints available under: http://localhost:8080/api/policies");
    }
}

