package com.example.e_com.Controller;

import com.example.e_com.Model.ProductModel;
import com.example.e_com.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController()
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<ProductModel>> getProducts(){
        return new ResponseEntity<>(service.getProducts(),HttpStatus.OK);
    }
    @GetMapping("/products/{id}")
    public ResponseEntity<ProductModel> getProduct(@PathVariable int id){
        ProductModel product = service.getProduct(id);
        if(product!=null)
            return new ResponseEntity<>(product, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<?> putProduct(@PathVariable int id , @RequestPart ProductModel product, @RequestPart MultipartFile imagefile){
        try{
            ProductModel prd = service.putProduct(id,product,imagefile);
            return new ResponseEntity<>(prd,HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(e,HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/products")
    public ResponseEntity<?>postProduct(@RequestPart ProductModel product, @RequestPart MultipartFile imagefile){
        try{
            ProductModel prd = service.postProduct(product,imagefile);
            return new ResponseEntity<>(prd,HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>(e,HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductById(@PathVariable int productId){
        ProductModel product = service.getProduct(productId);
        byte[] imageFile = product.getImageData();
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        ProductModel product = service.getProduct(id);
        if(product!=null){
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        } else{
            return new ResponseEntity<>("Product not found",HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("products/search")
    public ResponseEntity<List<ProductModel>> searchProduct(String keyword){
        List<ProductModel> prd = service.searchProduct(keyword);
        return new ResponseEntity<>(prd,HttpStatus.OK);
    }
}
