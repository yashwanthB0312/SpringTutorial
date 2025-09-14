package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {
    List<Student> products = Arrays.asList(
            new Student(1,"yashwanth",99),
            new Student(2,"Akshayan",99)
    );
    @GetMapping("/students")
    public List<Student> getProducts() {
        return products;
    }

    // Spring security does not enable post,put,delete methods without the x-csrf-token even dough post mapping is done
    // But without the spring security it is possible to do crud
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student std){
        products.add(std);
        return std;
    }

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
