package org.example.controller;

import org.example.model.Product;
import org.example.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AppController {

    @Autowired
    private AppService product;


    @GetMapping("hello")
    public String getname(){
        return "hello world";
    }

    @GetMapping("products")
    public List<Product> getProducts(){
        return product.callProduct();
    }

}
