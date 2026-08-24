package com.example.jarvis.command;

import org.springframework.stereotype.Component;

@Component
public class CommandParser {

    public String extractApplicationName(String command) {

        command = command.toLowerCase().trim();

        int openIndex = command.indexOf("open ");

        if (openIndex != -1) {
            return command.substring(openIndex + 5).trim();
        }

        int launchIndex = command.indexOf("launch ");

        if (launchIndex != -1) {
            return command.substring(launchIndex + 7).trim();
        }

        return null;
    }
}