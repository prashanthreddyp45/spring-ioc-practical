package com.example;
public class orderService {
    private orderRepository repository;
    public orderService(orderRepository repository) {
        this.repository = repository;
    }
    public void placeOrder() {
        System.out.println(" processing order");
        repository.saveOrder();
    }
}
