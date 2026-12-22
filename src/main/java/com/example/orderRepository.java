package com.example;
import org.springframework.stereotype.Component;

@Component
public class orderRepository {
    public void saveOrder() {
        System.out.println("Order saved successfully!");
    }
}