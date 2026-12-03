package com.one;

public abstract class OnlinePayment implements Payment{
    public String transactionId;
    public double amount;

    public OnlinePayment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }
    public void displayTransaction(){
        System.out.println(transactionId);
        System.out.println(amount);
    }
}
