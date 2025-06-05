package org.example.ordermanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderManagerApplication.class, args);
    }

}

// Добавить отдельный модуль под общие сущности, чтобы микросервисы не зависили друг от друга
// запушить из dockerhub
