package com.example.jarvis.controller;

import com.example.jarvis.service.JarvisService;
import org.springframework.web.bind.annotation.*;

@RestController
public class VoiceController {

    private final JarvisService jarvisService;

    public VoiceController(JarvisService jarvisService) {
        this.jarvisService = jarvisService;
    }

    @PostMapping("/voice-command")
    public String receiveVoice(@RequestParam String command) {

        System.out.println("Received from iPhone: " + command);

        return jarvisService.processCommand(command);
    }
}