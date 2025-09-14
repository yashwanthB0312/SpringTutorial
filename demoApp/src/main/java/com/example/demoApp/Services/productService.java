package com.example.demoApp.Services;

import com.example.demoApp.Models.Product;
import com.example.demoApp.repository.productRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class productService {
//    public List<Product> products = new ArrayList<>(Arrays.asList(
//            new Product(101,"Iphone",2,150000),
//            new Product(102,"imac",1,200000),
//            new Product(103,"vivo",2,100000)
//    ));
    @Autowired
    productRepo repo;
    public List<Product> getProducts(){
        return repo.findAll();
    }

    public Product getProduct(int id) {
        return repo.findById(id).orElse(new Product());
    }

    public void addProducts(Product product){
        repo.save(product);
    }

    public void putProduct(Product product){
        repo.save(product);
    }

    public void deleteProduct(int prdId) {
        repo.deleteById(prdId);
    }
}
