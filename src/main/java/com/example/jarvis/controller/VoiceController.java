package com.example.jarvis.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class VoiceController {

    @PostMapping("/voice-command")
    public String receiveVoice(@RequestParam String command) {

        System.out.println("Received from iPhone: " + command);

        return "Received: " + command;
    }
}