package org.example.controller;

import io.micrometer.core.annotation.Timed;
import org.example.service.DemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    private DemoService demoService;

    public DemoController(DemoService demoService) {
        this.demoService = demoService;
    }

    @GetMapping
    @Timed(value = "hello.request", description = "time to processing hello request")
    public String hello(@RequestParam(defaultValue = "world!") String name){
        return demoService.generateGreetings(name);
    }
}
