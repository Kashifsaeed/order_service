package com.attribe.orderservice;

import com.attribe.orderservice.service.OrderService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class OrderApplication {

	public static void main(String[] args) {

		SpringApplication.run(OrderApplication.class, args);
	}

}


@Configuration
class OrderConfig {
	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
}