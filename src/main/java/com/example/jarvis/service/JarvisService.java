package com.example.jarvis.service;

import org.springframework.stereotype.Service;

@Service
public class JarvisService {

    public String processCommand(String command) {

        command = command.toLowerCase().trim();

        if (command.contains("hello")) {
            return "Hello! How can I help you?";
        }

        if (command.contains("time")) {
            return "The current time is " +
                    java.time.LocalTime.now();
        }

        if (command.contains("google")) {

            try {
                new ProcessBuilder("open", "https://www.google.com").start();

                return "Opening Google";

            } catch (Exception e) {
                return "Sorry, I could not open Google";
            }
        }

        return "Sorry, I don't understand that command.";
    }
}