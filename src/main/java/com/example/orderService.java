package com.example;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class orderService {

    private orderRepository repository;

    @Autowired
    public void setRepository(orderRepository repository) {
        this.repository = repository;
    }
    @PostConstruct
    public void init() {
        System.out.println("orderService initialized");
    }

    public void placeOrder() {
        System.out.println("Processing order...");
        repository.saveOrder();
    }
    @PreDestroy
    public void cleanup() {
        System.out.println("orderService cleanup");
    }
}