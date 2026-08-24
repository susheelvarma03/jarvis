package com.example.jarvis.command;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ApplicationMapper {

    private final Map<String, String> applications = Map.of(
            "calculator", "Calculator",
            "terminal", "Terminal",
            "safari", "Safari",
            "chrome", "Google Chrome"
    );

    public String getApplicationName(String spokenName) {
        return applications.get(spokenName);
    }
}