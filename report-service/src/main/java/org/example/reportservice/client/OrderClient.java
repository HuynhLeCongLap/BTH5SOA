package org.example.reportservice.client;

import org.example.reportservice.dto.OrderDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

@Service
public class OrderClient {

    private final RestTemplate restTemplate;
    private final AuthClient authClient;

    private static final String ORDER_API = "http://localhost:8082/orders/";

    public OrderClient(RestTemplate restTemplate, AuthClient authClient) {
        this.restTemplate = restTemplate;
        this.authClient = authClient;
    }

    public OrderDTO getOrderById(int id) {
        String token = authClient.loginAndGetToken();
        HttpHeaders headers = new HttpHeaders();
        if (token != null) headers.setBearerAuth(token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        ResponseEntity<OrderDTO> resp = restTemplate.exchange(ORDER_API + id, HttpMethod.GET, entity, OrderDTO.class);
        return resp.getBody();
    }

    public java.util.List<OrderDTO> getAllOrders() {
        String token = authClient.loginAndGetToken();
        HttpHeaders headers = new HttpHeaders();
        if (token != null) headers.setBearerAuth(token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        ResponseEntity<OrderDTO[]> resp = restTemplate.exchange(ORDER_API, HttpMethod.GET, entity, OrderDTO[].class);
        OrderDTO[] arr = resp.getBody();
        if (arr == null) return java.util.Collections.emptyList();
        return java.util.Arrays.asList(arr);
    }
}
    