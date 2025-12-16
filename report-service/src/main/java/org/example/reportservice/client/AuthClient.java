package org.example.reportservice.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthClient {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${auth.service.url:http://localhost:8080}")
    private String authServiceUrl;

    @Value("${auth.service.username:lap}")
    private String username;

    @Value("${auth.service.password:123}")
    private String password;

    public AuthClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String loginAndGetToken() {
        try {
            String url = authServiceUrl + "/login";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            Map<String, String> body = new HashMap<>();
            body.put("username", username);
            body.put("password", password);

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(body, headers);

            String resp = restTemplate.postForObject(url, entity, String.class);
            if (resp == null) return null;

            // Try parse JSON {"token": "..."} or plain string
            try {
                JsonNode node = objectMapper.readTree(resp);
                if (node.has("token")) return node.get("token").asText();
                if (node.has("accessToken")) return node.get("accessToken").asText();
            } catch (Exception ignored) {}

            // fallback: assume resp is token or JSON string
            return resp.replaceAll("[\"\\s]", "");
        } catch (Exception e) {
            return null;
        }
    }
}
