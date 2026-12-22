package com.example;
import org.springframework.stereotype.Component;

@Component
public class orderService {

    private final orderRepository repository;

    public orderService(orderRepository repository) {
        this.repository = repository;
    }

    public void placeOrder() {
        System.out.println("  order processing ...");
        repository.saveOrder();
    }
}
