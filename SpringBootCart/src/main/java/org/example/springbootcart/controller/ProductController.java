package org.example.springbootcart.controller;


import org.example.springbootcart.model.Product;
import org.example.springbootcart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {
    @RequestMapping("/api")
    public String greet(){
        return "new data go to add";
    }


    private ProductService productService;
    public  ProductController(ProductService productService){
        this.productService = productService;
    }

    @RequestMapping("/products")
    public List<Product> getAllProducts(){
         return productService.getAllProducts();
    }

    @RequestMapping("/products/{id}")
    public Product getProduct(@PathVariable int id){
        return productService.getProductById(id);
    }


}
