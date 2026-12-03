package com.one;

public class Customer {
    private int customerId;
    private String name;
    private Address addr;
    public Customer(int customerId, String name, Address addr) {
        this.customerId = customerId;
        this.name = name;
        this.addr = addr;
    }
public void displayCustomer(){
        System.out.println(customerId+" "+name);
        addr.displayAddress();
}


}
