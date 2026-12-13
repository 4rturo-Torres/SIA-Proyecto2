package com.example.demo.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
@SuppressWarnings("removal")
public class IaService {

    @Value("${gemini.api.key}")
    private String apiKey;

    public String generarRecomendacion(String contextoDatos) {
        // Endpoint de Gemini (modelo 3.5-flash-lite)
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent?key=" + apiKey;


        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> part = new HashMap<>();
        part.put("text", "Eres un analista de ventas. Basado en estos datos: [" + contextoDatos + "], dame una recomendación breve (máximo 3 líneas) para mejorar las ventas o qué producto promover.");

        Map<String, Object> content = new HashMap<>();
        content.put("parts", Collections.singletonList(part));

        Map<String, Object> body = new HashMap<>();
        body.put("contents", Collections.singletonList(content));

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);
            Map<String, Object> responseBody = response.getBody();

            List candidates = (List) responseBody.get("candidates");
            Map candidate = (Map) candidates.get(0);
            Map contentResp = (Map) candidate.get("content");
            List partsResp = (List) contentResp.get("parts");
            Map partResp = (Map) partsResp.get(0);

            return (String) partResp.get("text");
        } catch (Exception e) {
            return "No se pudo generar la recomendación en este momento. Verifica tu API Key. Error: " + e.getMessage();
        }
    }
}