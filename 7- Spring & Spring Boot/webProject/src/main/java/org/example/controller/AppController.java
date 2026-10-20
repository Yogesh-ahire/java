package org.example.controller;

import org.example.model.Product;
import org.example.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("add")
    public String addProduct(@RequestBody Product p){
      return product.addProduct(p);
    }

    @PutMapping("update")
    public String update(@RequestBody Product p){
        return product.update(p);
    }

    @DeleteMapping("delete/{id}")
    public String delete(@PathVariable("id") int id){
        return product.delete(id);
    }
}
