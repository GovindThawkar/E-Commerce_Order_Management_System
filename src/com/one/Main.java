package com.one;

import javax.smartcardio.Card;

public class Main {
    public static void processPayment(Payment payment, double amount){
        payment.pay(amount);
    }
    public static void main(String [] args){
        Address addr = new Address("101","MG ROad","Ballore","560001");

        Customer cus = new Customer(101,"Rahul",addr);
        cus.displayCustomer();

        /////////////////////////////////////////////////////

        Product p1 = new Product(1,"Laptop",55000);
        Product p2 = new Product(2,"Mobile",15000);
        Product p3 = new Product(3,"HeadBand",5000);

        Seller sell = new Seller("TechStore",p1,p2,p3);

        sell.displayProducts();


        /////////////////////////////////////////////////////////

        Order ord = new Order(5001,cus);

        ord.addProduct(p1,1);
        ord.addProduct(p2,2);
        ord.addProduct(p3,1);

        ord.displayOrder();

        double total = ord.getTotal();

        System.out.println(total);

        UpiPayment upi = new UpiPayment("110011",total,"rahul@upi");

        Payment pay = upi;
        processPayment(pay,total);

        upi.displayTransaction();

        upi.process();

        CardPayment card = new CardPayment("12121",total,"119835471");

        processPayment(card,total);

        card.displayTransaction();









    }
}
