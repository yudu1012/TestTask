package com.example.demo.service;


import com.example.demo.entity.ProcessingLog;
import com.example.demo.entity.User;
import com.example.demo.repository.ProcessingLogRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ProcessService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final UserRepository userRepository;
    private final ProcessingLogRepository logRepository;

    @Value("${internal.token}")
    private String internalToken;

    @Value("${internal.data-api-url}")
    private String dataApiUrl;

    public ProcessService(UserRepository userRepository, ProcessingLogRepository logRepository) {
        this.userRepository = userRepository;
        this.logRepository = logRepository;
    }

    public String processText(String email, String text) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Internal-Token", internalToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(Map.of("text", text), headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(
                dataApiUrl + "/api/transform", entity, Map.class);

        String result = (String) response.getBody().get("result");

        User user = userRepository.findByEmail(email).orElseThrow();
        ProcessingLog log = new ProcessingLog();
        log.setUser(user);
        log.setInputText(text);
        log.setOutputText(result);
        logRepository.save(log);

        return result;
    }
}