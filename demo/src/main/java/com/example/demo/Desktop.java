package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
// @Primary // They are given when there is more object to the same type to take this one
public class Desktop implements Computer{
    @Override
    public void build() {
        System.out.println("Desktop is running...");
    }
}
