package org.example.service;

import org.example.Notification;
import org.example.Shipping;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @KafkaListener(topics = "sent_orders", groupId = "notification_group", containerFactory = "notificationKafkaListenerContainerFactory")
    public void sendNotification(Shipping shipping) {
        Notification notification = new Notification(
                shipping.getOrderId(),
                "Ваш заказ #" + shipping.getOrderId() + " был успешно отправлен!"
        );

        System.out.println("Отправлено уведомление: " + notification.getMessage());
    }
}

