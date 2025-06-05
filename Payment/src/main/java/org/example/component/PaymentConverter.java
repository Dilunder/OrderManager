package org.example.component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.Order;
import org.example.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentConverter {

    private final ObjectMapper mapper;

    public PaymentConverter(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public Payment convertToPayment(String stringOrder) {

        Order order = getOrderFromJson(stringOrder);

        return Payment.getPayment(order);
    }

    private Order getOrderFromJson(String order){
        try {
            return mapper.readValue(order, Order.class);
        } catch (JsonProcessingException e) {
            System.out.println("Failed to convert JSON to Order: " + e.getMessage());
            throw new RuntimeException("Failed to convert JSON to Order", e);
        }
    }
}
