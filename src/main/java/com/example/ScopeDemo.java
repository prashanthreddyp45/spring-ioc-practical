package com.example;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ScopeDemo {

    public ScopeDemo() {
        System.out.println("ScopeDemo object created!");
    }
}
