package org.example.service;

import org.example.Order;

public interface IOrderService {
    Order createOrder(Order order);
    Order updateOrder(Order order);
    Order getOrder(Long id);
    Order deleteOrder(Long id);
}
