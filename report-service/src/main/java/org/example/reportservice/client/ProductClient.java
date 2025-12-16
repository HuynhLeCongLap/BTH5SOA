package org.example.reportservice.client;

import org.example.reportservice.dto.ProductDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

@Service
public class ProductClient {

    private final RestTemplate restTemplate;
    private final AuthClient authClient;

    // KHÔNG đưa ra config
    private static final String PRODUCT_API = "http://localhost:8081/products/";

    public ProductClient(RestTemplate restTemplate, AuthClient authClient) {
        this.restTemplate = restTemplate;
        this.authClient = authClient;
    }

    public ProductDTO getProductById(Long id) {
        String token = authClient.loginAndGetToken();
        HttpHeaders headers = new HttpHeaders();
        if (token != null) headers.setBearerAuth(token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        ResponseEntity<ProductDTO> resp = restTemplate.exchange(PRODUCT_API + id, HttpMethod.GET, entity, ProductDTO.class);
        return resp.getBody();
    }
}
