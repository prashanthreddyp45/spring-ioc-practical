package com.example;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        orderRepository repository = new orderRepository();
        orderService service = new orderService(repository);
        service.placeOrder();
    }
}
