package com.example;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        ScopeDemo obj1 = context.getBean(ScopeDemo.class);
        ScopeDemo obj2 = context.getBean(ScopeDemo.class);

        System.out.println(obj1 == obj2);

        context.close();
    }
}
