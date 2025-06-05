package org.example.service;

import org.example.Payment;
import org.example.Shipping;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    private final KafkaTemplate<String, Shipping> kafkaTemplate;

    public ShippingService(KafkaTemplate<String, Shipping> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "payed_orders", groupId = "shipping_group", containerFactory = "shippingKafkaListenerContainerFactory")
    public void processShipping(Payment payment) {
        try {
            Thread.sleep(2000);

            Shipping shipping = new Shipping();
            shipping.setOrderId(payment.getOrderId());
            shipping.setStatus(Shipping.Status.SHIPPED);

            kafkaTemplate.send("sent_orders", shipping);
            System.out.println("Заказ " + payment.getOrderId() + " успешно отправлен");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Процесс отгрузки прерван для заказа: " + payment.getOrderId());
        }
    }
}