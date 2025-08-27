package itmo.sergeysechin.gatewayserver.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fallback/users")
public class UserController {

    public UserController() {
    }

    @GetMapping
    public String fallbackForUserService(){
        return "Order service is not visible";
    }
}
