package com.ffucks.controllers;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

@Profile({"dev","test"})
@RestController
@RequestMapping("/internal")
public class InternalController {

    @GetMapping("/ping")
    public String ping() { return "pong"; }

    @PostMapping("/seed")
    public String seed(@RequestParam(defaultValue = "10") int n) {
        // ... faz seed de dados fictícios
        return "seeded " + n;
    }
}
