package org.example.dataapi.controller;


import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TransformController {

    @PostMapping("/transform")
    public Map<String, String> transform(@RequestBody Map<String, String> body) {
        String text = body.get("text");
        String result = text.toUpperCase() + "_BY_SERVICE_B";
        return Map.of("result", result);
    }
}