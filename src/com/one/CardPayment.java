package com.one;

public class CardPayment extends OnlinePayment{
    private String cardNumber;

    public CardPayment(String transactionId,double amount, String cardNumber){
        super(transactionId, amount);
        this.cardNumber = cardNumber;
    }

    public void pay(double amount){
        System.out.println(amount);
        System.out.println(cardNumber);
    }
}
