package com.attribe.orderservice.client;

import com.attribe.orderservice.dto.ProductDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProductClient {

    private final RestTemplate restTemplate;

    @Value("${product.service.url}")
    private String productServiceUrl;

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ProductDto getProductById(Long id) {
        String url = this.productServiceUrl + "/api/products/" + id;
        return this.restTemplate.getForObject(url, ProductDto.class);
    }
}
