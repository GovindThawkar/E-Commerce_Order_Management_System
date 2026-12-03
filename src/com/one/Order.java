package com.one;

public class Order {
    private int orderId;
    private Customer cust;
    private OrderItem item1;
    private OrderItem item2;
    private OrderItem item3;

    public Order(int orderId, Customer cust) {
        this.orderId = orderId;
        this.cust = cust;

    }
    public void addProduct(Product pro, int quantity){
        if(item1==null){
            item1 = new OrderItem(pro,quantity);
        }
        else if(item2 == null){
            item2 = new OrderItem(pro,quantity);
        }
        else if(item3 == null){
            item3 = new OrderItem(pro, quantity);
        }
        else{
            System.out.println("Order is full");
        }
    }

    public double calculateTotal(){
        double total =0 ;
        if(item1 != null){
            total = total + item1.getItemTotal();
        }
        if(item2 != null){
            total = total + item2.getItemTotal();
        }
        if(item3 != null){
            total = total + item3.getItemTotal();
        }
        return total;
    }
    public double getTotal(){
        return calculateTotal();
    }
    public void displayOrder(){
        System.out.println(orderId);
        if(item1!=null) item1.displayItem();;
        if(item2!=null) item2.displayItem();
        if(item3!=null) item3.displayItem();

        System.out.println(calculateTotal());

    }

}
