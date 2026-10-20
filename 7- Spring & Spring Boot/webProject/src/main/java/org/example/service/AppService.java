package org.example.service;

import org.example.model.Product;
import org.example.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppService {

    @Autowired
    private ProductRepo repo;

    public String addProduct(Product product) {
        return repo.addProduct(product);
    }

    public List<Product> callProduct(){
        return repo.getProducts();
    }

    public String update(Product p) {
        return repo.update(p);
    }

    public String delete(int id) {
        return repo.delete(id);
    }
}
