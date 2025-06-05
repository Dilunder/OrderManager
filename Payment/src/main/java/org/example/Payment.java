package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Getter
@ToString
@NoArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private Long orderId;
    @Setter
    private BigDecimal amount;
    @Setter
    private Status status = Status.WAITING;

    public Payment(Long id, Long orderId){
        this.id = id;
        this.orderId = orderId;
    }

    public static Payment getPayment(Order order){

        Payment payment = new Payment();
        payment.setOrderId(order.getId());
        payment.setAmount(order.getPrice()
                .multiply(BigDecimal
                        .valueOf(order
                                .getQuantity())));

        return payment;
    }

    public enum Status{
        WAITING, PAID, FAILED
    }
}
