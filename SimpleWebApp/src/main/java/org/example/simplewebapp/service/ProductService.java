package org.example.simplewebapp.service;

import org.example.simplewebapp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {


    // here we are list of products of madel prodel having constructor id price name
    // each ref is stored in list interface
    List<Product>  products= new ArrayList<>(Arrays.asList(
            new Product(101,1200,"iphone5"),
            new Product(102,1204,"iphone4"),
            new Product(103,12050,"iphone3"),
            new Product(104,120550,"iphone2")
    )) ;
    public List<Product> getproducts(){
        return products;
    }

    public Product getProductById(int prodId){
        Product product =  products.stream()
                .filter(p->p.getProdId() == prodId)
                .findFirst().get();

        return product;
    }

    public Product getProductByName(String name) {
        return products.stream()
                .filter(p -> p.getProdName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void addProduct(Product prod){
        products.add(prod);
    }

}
