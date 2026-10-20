package org.example.model;

public class Product {
    private int id;
    private String name;
    private double price;
    private String categary;

    public Product() {
    }

    public Product(int id, String name, double price, String categary) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.categary = categary;
    }

    //there are getters and setter below it

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategary() {
        return categary;
    }

    public void setCategary(String categary) {
        this.categary = categary;
    }

}
