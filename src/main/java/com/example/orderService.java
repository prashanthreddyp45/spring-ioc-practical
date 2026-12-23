package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class orderService {

    private orderRepository repository;

    @Autowired
    public void setRepository(orderRepository repository) {
        this.repository = repository;
    }

    public void placeOrder() {
        System.out.println("Processing order...");
        repository.saveOrder();
    }
}