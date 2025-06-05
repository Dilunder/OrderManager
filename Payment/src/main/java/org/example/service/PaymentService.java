package org.example.service;

import org.example.Order;
import org.example.Payment;
import org.example.component.PaymentConverter;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final KafkaTemplate<String, Payment> kafkaTemplate;
    private final PaymentConverter paymentConverter;

    public PaymentService(KafkaTemplate<String, Payment> kafkaTemplate, PaymentConverter paymentConverter) {
        this.kafkaTemplate = kafkaTemplate;
        this.paymentConverter = paymentConverter;
    }

    @KafkaListener(topics = "new_orders", groupId = "payment_group", containerFactory = "paymentKafkaListenerContainerFactory")
    public void transferOrders(Order order) {
        try {
            System.out.println("Received order: " + order);
            Payment payment = Payment.getPayment(order);
            Thread.sleep(1000);
            payment.setStatus(Payment.Status.PAID);
            kafkaTemplate.send("payed_orders", payment);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted", e);
        } catch (Exception e) {
            System.out.println("Failed to process order: " + e.getMessage());
            throw new RuntimeException("Failed to process order", e);
        }
    }
}
