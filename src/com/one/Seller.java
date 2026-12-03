package com.one;
public class Seller {

    private String sellerName;
    private Product p1;
    private Product p2;
    private Product p3;

    public Seller(String sellerName,Product p1,Product p2,Product p3) {
        this.sellerName = sellerName;
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    public void displayProducts() {

        System.out.println(sellerName);

        p1.displayProduct();
        p2.displayProduct();
        p3.displayProduct();
    }
}