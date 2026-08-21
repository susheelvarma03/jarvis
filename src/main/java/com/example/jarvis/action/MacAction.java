package com.example.jarvis.action;

import org.springframework.stereotype.Component;

@Component
public class MacAction {

    public String openGoogle() {
        try {
            new ProcessBuilder(
                    "open",
                    "https://www.google.com"
            ).start();

            return "Opening Google";

        } catch (Exception e) {
            return "Sorry, I could not open Google";
        }
    }

    public String openApplication(String applicationName) {

        try {
            new ProcessBuilder(
                    "open",
                    "-a",
                    applicationName
            ).start();

            return "Opening " + applicationName;

        } catch (Exception e) {
            return "Sorry, I could not open " + applicationName;
        }
    }
}