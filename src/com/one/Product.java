package com.one;

public class Product {
    private int productInt;
    private String productName;
    private double price;

    public Product(int productInt, String productName, double price) {
        this.productInt = productInt;
        this.productName = productName;
        this.price = price;
    }

    public int getProductInt() {
        return productInt;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
    public void displayProduct(){
        System.out.println(productInt+" "+productName+" "+price);
    }
}
