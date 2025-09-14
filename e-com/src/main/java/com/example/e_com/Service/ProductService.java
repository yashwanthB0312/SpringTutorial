package com.example.e_com.Service;

import com.example.e_com.Model.ProductModel;
import com.example.e_com.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

    public List<ProductModel> getProducts(){
        return repo.findAll();
    }

    public ProductModel getProduct(int id){
        return repo.findById(id).orElse(new ProductModel());
    }

    public ProductModel putProduct(int id,ProductModel product,MultipartFile imagefile) throws IOException {
        product.setImageName(imagefile.getOriginalFilename());
        product.setImageType(imagefile.getContentType());
        product.setImageData(imagefile.getBytes());
        return repo.save(product);
    }


    public void deleteProduct(int id){
        repo.deleteById(id);
    }

    public ProductModel postProduct(ProductModel product, MultipartFile imagefile) throws IOException{
        product.setImageName(imagefile.getOriginalFilename());
        product.setImageType(imagefile.getContentType());
        product.setImageData(imagefile.getBytes());
        return repo.save(product);
    }

    public List<ProductModel> searchProduct(String keyword) {
        return repo.searchProduct(keyword);
    }
}
