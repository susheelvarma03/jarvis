package com.example.jarvis.service;

import com.example.jarvis.action.MacAction;
import org.springframework.stereotype.Service;

@Service
public class JarvisService {

    private final MacAction macAction;

    public JarvisService(MacAction macAction) {
        this.macAction = macAction;
    }

    public String processCommand(String command) {

        command = command.toLowerCase().trim();

        if (command.contains("hello")) {
            return "Hello! How can I help you?";
        }

        if (command.contains("time")) {
            return "The current time is "
                    + java.time.LocalTime.now();
        }

        if (command.contains("google")) {
            return macAction.openGoogle();
        }

        if (command.contains("calculator")) {
            return macAction.openApplication("Calculator");
        }

        if (command.contains("terminal")) {
            return macAction.openApplication("Terminal");
        }

        if (command.contains("chrome")) {
            return macAction.openApplication("Google Chrome");
        }

        if (command.contains("safari")) {
            return macAction.openApplication("Safari");
        }

        return "Sorry, I don't understand that command.";
    }
}