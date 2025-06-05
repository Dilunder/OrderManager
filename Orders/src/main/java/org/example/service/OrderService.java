package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.example.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@Slf4j
public class OrderService implements IOrderService {
    @Autowired
    private KafkaTemplate<String, Order> kafkaTemplate;
    private List<Order> orders = new ArrayList<>();

    @Override
    public Order createOrder(Order order) {
        log.info("Create new order");

        if (order == null) {
            System.out.println("Order can't be null");
            return new Order();
        }
        orders.add(order);
        kafkaTemplate.send("new_orders", order);
        return order;
    }

    @Override
    public Order updateOrder(Order order) {
        log.info("Update order with id: " + order.getId());

        if (order == null) {
            System.out.println("Order can't be null");
            return new Order();
        }

        kafkaTemplate.send("new_orders", order);
        // добавление обновления заказа (его перезапись)
        return order;
    }

    @Override
    public Order getOrder(Long id) {
        log.info("Get order with id: " + id);

        if (false) {
            System.out.println("There is no such order");
            return new Order();
            // доделать проверку из бд
        }

        for (Order order : orders){
            if (Objects.equals(order.getId(), id)){
                return order;
            }
        }

        return new Order();
    }

    @Override
    public Order deleteOrder(Long id) {
        log.info("Delete order with id: " + id);

        orders.removeIf(order -> order.getId().equals(id));

        return new Order();
        // удалить из бд
    }
}
