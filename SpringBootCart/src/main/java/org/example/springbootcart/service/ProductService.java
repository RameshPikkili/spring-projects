package org.example.springbootcart.service;

import org.example.springbootcart.model.Product;
import org.example.springbootcart.repo.ProductRep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRep productRep;

    public List<Product> getAllProducts(){
        return  productRep.findAll();
    }

    public Product getProductById(int id){
        return productRep.findById(id).orElse(new Product());
    }
}
