package com.one;

public class OrderItem {
    private Product pro;
    private int quantity;

    public OrderItem(Product pro, int quantity) {
        this.pro = pro;
        this.quantity = quantity;
    }

    public double getItemTotal(){
        return pro.getPrice();
    }

    public void displayItem(){
        System.out.println(pro.getProductName() +" "+ quantity+" "+pro.getPrice()+" "+getItemTotal());
    }


}
