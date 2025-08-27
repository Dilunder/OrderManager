package org.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
//    @Bean
//    public OpenAPI customOpenAPI() {
//        return new OpenAPI()
//                .info(new Info()
//                        .title("API Documentation")
//                        .version("1.0")
//                        .description("API documentation for Spring Boot application")
//                        .contact(new Contact().email("qwerty@yandex.ru").name("Tom")));
//    }
}

// для теста http://localhost:8080/swagger-ui/index.html?groups=public#/order-controller