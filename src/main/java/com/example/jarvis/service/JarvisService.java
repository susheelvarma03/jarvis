package com.example.jarvis.service;

import com.example.jarvis.action.MacAction;
import com.example.jarvis.command.ApplicationMapper;
import com.example.jarvis.command.CommandParser;
import org.springframework.stereotype.Service;

@Service
public class JarvisService {

    private final MacAction macAction;
    private final CommandParser commandParser;
    private final ApplicationMapper applicationMapper;

    public JarvisService(
            MacAction macAction,
            CommandParser commandParser,
            ApplicationMapper applicationMapper) {

        this.macAction = macAction;
        this.commandParser = commandParser;
        this.applicationMapper = applicationMapper;
    }

    public String processCommand(String command) {

        command = command.toLowerCase().trim();

        String application = commandParser.extractApplicationName(command);

        if (application != null) {

            String macApplication =
                    applicationMapper.getApplicationName(application);

            if (macApplication != null) {
                return macAction.openApplication(macApplication);
            }
        }

        if (command.contains("google")) {
            return macAction.openGoogle();
        }

        if (command.contains("hello")) {
            return "Hello! How can I help you?";
        }

        if (command.contains("time")) {
            return "The current time is "
                    + java.time.LocalTime.now();
        }

        return "Sorry, I don't understand the command.";
    }
}