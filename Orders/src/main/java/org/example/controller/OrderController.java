package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.Order;
import org.example.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Class name for description, as an example") // помечается как отдельный контроллер
@RestController
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @Operation(description = "Send query that creates new order")
    @ApiResponses(@ApiResponse(responseCode = "201", description = "Order created"))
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
    @Parameter(name = "id", description = "unique identificator", example = "1")
    public ResponseEntity<Order> deleteOrder(@RequestParam(required = false) Long id){
        return ResponseEntity.status(HttpStatus.FOUND).body(orderService.deleteOrder(id));
    }
}
