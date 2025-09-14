package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    // field injection
    @Autowired // Which is used to connect with the Computer [ it has two class of laptop, desktop] type

    @Qualifier("desktop") // which is used to select the object type in the [laptop,desktop] on Computer
    private Computer comp;

    // constructor injection
    /*
    public Dev(Laptop lap){
        this.comp=lap;
    }
    */
    // Setter injection
    /*
    @Autowired
    public void setComp(Laptop lap){
        this.comp = lap;
    }
    */
    public void print(){
        comp.build();
        System.out.println("Hello, world");
    }
}
