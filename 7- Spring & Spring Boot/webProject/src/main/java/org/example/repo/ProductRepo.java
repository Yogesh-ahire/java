package org.example.repo;

import org.example.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepo {
    List<Product> products = new ArrayList<>();
    public  ProductRepo(){
        products.add(new Product(1,"iPhone 15", 799.99, "Mobile"));
        products.add(new Product(2,"samsung galaxy s24", 634.99, "Mobile"));
        products.add(new Product(3,"dell inspiron 15", 746.99, "Laptop"));
        products.add(new Product(4,"sony wh-10000xm5", 356.99, "Headphone"));
        products.add(new Product(5,"Apple watch serise 9", 93.99, "smart watch"));
        products.add(new Product(6,"Nike aie max", 462.99, "shoes"));

    }


    public List<Product> getProducts() {
        return products;
    }
}

