package com.jdl;

public class Product {

    private String name;
    private double price;
    private double discount;

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    // Calculate discount
    public double calculateDiscount() {
        return (price * discount) / 100;
    }

    public double getFinalPrice() {
        return price - calculateDiscount();
    }
}
