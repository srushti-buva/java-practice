package com.jdl;

public class MainClass {

    public static void main(String[] args) {

        Product p = new Product();

        p.setName("Laptop");
        p.setPrice(50000);
        p.setDiscount(10);

        System.out.println("Product Name: " + p.getName());
        System.out.println("Original Price: " + p.getPrice());
        System.out.println("Discount: " + p.getDiscount() + "%");

        System.out.println("Discount Amount: " + p.calculateDiscount());

        System.out.println("Final Price: " + p.getFinalPrice());
        
       
    }
}