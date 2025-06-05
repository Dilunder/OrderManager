package org.example.controller;

import org.example.Order;
import org.example.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders/createOrder")
    public ResponseEntity<Order> createOrder(@RequestBody Order order){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(order));
    }

    @PutMapping("/orders/updateOrder")
    public ResponseEntity<Order> updateOrder(@RequestBody Order order){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.updateOrder(order));
    }

    @GetMapping("/orders/getOrderById")
    public ResponseEntity<Order> getOrder(@RequestParam(required = false) Long id){
        return ResponseEntity.status(HttpStatus.FOUND).body(orderService.getOrder(id));
    }

    @DeleteMapping("/orders/deleteOrderById")
    public ResponseEntity<Order> deleteOrder(@RequestParam(required = false) Long id){
        return ResponseEntity.status(HttpStatus.FOUND).body(orderService.deleteOrder(id));
    }
}
