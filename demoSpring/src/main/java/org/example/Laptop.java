package org.example;

public class Laptop implements Computer{
    Laptop(){
        System.out.println("Laptop is running...");
    }
    public void build(){
        System.out.println("hello, Laptop build is running...");
    }
}
