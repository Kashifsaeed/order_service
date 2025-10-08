package com.attribe.orderservice.service;

import com.attribe.orderservice.client.ProductClient;
import com.attribe.orderservice.dto.ProductDto;
import com.attribe.orderservice.model.Order;
import com.attribe.orderservice.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    ProductClient productClient;
    OrderRepository orderRepository;
    public OrderService(ProductClient productClient, OrderRepository orderRepository) {
        this.productClient = productClient;
        this.orderRepository = orderRepository;
    }

//    public Order getOrderById(Long id) {
//
//    }
    public List<Order> getAll(){
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order update(Long id, Order order) {

        Order existing  = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));

        existing.setProductId(order.getProductId());
        existing.setQuantity(order.getQuantity());
        existing.setTotalPrice(order.getTotalPrice());
        return orderRepository.save(existing);
    }


    public Order placeOrder(Long productId, Integer quantity) {
        ProductDto fetched = productClient.getProductById(productId);
        if (fetched.getStock() < quantity) {
            throw new RuntimeException("insufficient stock");
        }

        Order order = new Order();
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setTotalPrice(fetched.getPrice()*quantity);
        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

//    public Order getOrderById(long id) {
//        return orderRepository.getById(id);
//    }
}
