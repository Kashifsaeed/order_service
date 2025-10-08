package com.attribe.orderservice.controller;

import com.attribe.orderservice.dto.OrderDto;
import com.attribe.orderservice.dto.ProductDto;
import com.attribe.orderservice.model.Order;
import com.attribe.orderservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService orderService) {
        this.service = orderService;
    }

    @GetMapping("/test")
    public String test() { return "test"; }

    @GetMapping
    public ResponseEntity<List<Order>>  getOrders() {
        return ResponseEntity.ok(this.service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOrderById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id, @RequestBody Order updated) {
        return ResponseEntity.ok(this.service.update(id, updated));
    }

    @DeleteMapping("/{id}")
    public void deleteOrderById(@PathVariable Long id) {
        service.deleteOrder(id);
    }
//    @GetMapping("/{id}")
//    public ResponseEntity<ProductDto> getOrderById(@PathVariable("id") Long id) {
//        ProductDto fetched = service.getOrder(id);
//        return ResponseEntity.ok(fetched);
//    }

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestParam Long productId , @RequestParam Integer quantity) {
        Order order = service.placeOrder(productId, quantity);
        return ResponseEntity.ok(order);
    }

}
