package org.example.simplewebapp.controller;

import org.example.simplewebapp.model.Product;
import org.example.simplewebapp.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
private  ProductService productService;

 public  ProductController(ProductService productService){
    this.productService = productService;
}

 @RequestMapping("/products")
    public List<Product> getProducts(){
        return  productService.getproducts();
    }

    // we can also use this annotation @GetMapping
    @RequestMapping("/products/byid/{prodId}")
    public Product getProductById(@PathVariable  int prodId){
         return productService.getProductById(prodId);
    }

    @RequestMapping("/products/byname/{name}")
    public Product getProductByName(@PathVariable String name){
        return productService.getProductByName(name);
    }

    @PostMapping("/products")
    public void addproduct(@RequestBody Product prod){
           productService.addProduct(prod);
    }
}
