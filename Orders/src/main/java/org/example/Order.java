package org.example;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Order implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long customerId;
    @Enumerated(EnumType.STRING)
    private Status status = Status.CREATED;
    private int quantity;
    @Schema(description = "unique identificator price", example = "1000")
    private BigDecimal price;

    public void validateStatus(Status orderStatus, Status... currentStatuses){
        if (!Set.of(currentStatuses).contains(orderStatus)){
            throw new IllegalStateException("Переход из текущего состояние в новое запрещено!");
        }
    }

    public void markPaid(){
        validateStatus(Status.PAID, Status.CREATED);
        this.status = Status.PAID;
    }

    public void markCanceled(){
        validateStatus(Status.CANCELED, Status.CREATED, Status.PAID);
        this.status = Status.CANCELED;
    }

    public void markSent(){
        validateStatus(Status.SENT, Status.PAID);
        this.status = Status.SENT;
    }

    public void markDelivered(){
        validateStatus(Status.DELIVERED, Status.SENT);
        this.status = Status.DELIVERED;
    }

    public enum Status{
        CREATED, PAID, SENT, DELIVERED, CANCELED
    }
}