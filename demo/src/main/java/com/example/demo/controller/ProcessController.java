package com.example.demo.controller;


import com.example.demo.dto.ProcessRequest;
import com.example.demo.service.ProcessService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProcessController {

    private final ProcessService processService;

    public ProcessController(ProcessService processService) {
        this.processService = processService;
    }

    @PostMapping("/process")
    public ResponseEntity<Map<String, String>> process(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestBody ProcessRequest req) {

        String result = processService.processText(userDetails.getUsername(), req.text());
        return ResponseEntity.ok(Map.of("result", result));
    }
}