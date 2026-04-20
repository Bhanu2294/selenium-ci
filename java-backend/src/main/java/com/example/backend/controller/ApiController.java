package com.example.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class ApiController {
    private static final List<String> ITEMS = List.of(
            "Selenium",
            "Continuous Integration",
            "Jenkins",
            "Python",
            "Automation"
    );

    @PostMapping("/api/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> payload) {
        String username = payload.getOrDefault("username", "");
        String password = payload.getOrDefault("password", "");
        if ("admin" .equals(username) && "password123" .equals(password)) {
            return ResponseEntity.ok(Map.of("message", "Login successful", "status", "success"));
        }
        return ResponseEntity.ok(Map.of("message", "Invalid credentials", "status", "error"));
    }

    @GetMapping("/api/search")
    public ResponseEntity<Map<String, Object>> search(@RequestParam(name = "q", required = false, defaultValue = "") String q) {
        String query = q == null ? "" : q.toLowerCase();
        List<String> results = ITEMS.stream()
                .filter(item -> item.toLowerCase().contains(query))
                .collect(Collectors.toList());
        return ResponseEntity.ok(Map.of("results", results));
    }
}
