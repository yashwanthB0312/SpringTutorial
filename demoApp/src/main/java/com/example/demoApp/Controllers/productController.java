package com.example.demoApp.Controllers;

import com.example.demoApp.Models.Product;
import com.example.demoApp.Services.productService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class productController {
    @Autowired
    productService Service;
    @RequestMapping("/products")
    public List<Product> getProducts(){
        return Service.getProducts();
    }

    @RequestMapping("/products/{id}")
    public Product getProduct(@PathVariable int id){
        return Service.getProduct(id);
    }

    @PostMapping("/products")
    public void addProducts(@RequestBody Product product){
        Service.addProducts(product);
    }

    @PutMapping("/products")
    public void putProducts(@RequestBody Product product){
        Service.putProduct(product);
    }

    @DeleteMapping("/products/{prdId}")
    public void deleteProduct(@PathVariable int prdId){
        Service.deleteProduct(prdId);
    }
}
