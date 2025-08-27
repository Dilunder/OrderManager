package org.example.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private final Counter counter;

    public DemoService(MeterRegistry meterRegistry) {
        this.counter = Counter.builder("greeting.counter")
                .description("Counts number of greetings")
                .register(meterRegistry);
    }

    public String generateGreetings(String name){
        counter.increment();
        return "Hello " + name;
    }
}
