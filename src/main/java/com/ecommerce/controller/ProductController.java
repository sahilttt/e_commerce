package com.ecommerce.controller;

import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
public class ProductController {

    @Autowired
    private ProductService service;

    // CREATE
    @PostMapping("/product")
    public Product addProduct(@RequestBody Product p){
        return service.saveProduct(p);
    }

    // PAGINATION API 🔥
    @GetMapping("/products-page")
    public Page<Product> getProducts(Pageable pageable){
        return service.getProducts(pageable);
    }
}