package com.one;

public class UpiPayment extends OnlinePayment implements Refundable,Reversible{
    private String upiId;
    public UpiPayment(String transactionId,double amount,String upiId) {
        super(transactionId, amount);
        this.upiId = upiId;
    }
    public void pay(double amount){
        System.out.println(upiId+" "+amount+" ");
    }
    public void process(){
        System.out.println("Resolving Default Method Conflict");

        Refundable.super.process();
        Reversible.super.process();
    }
}
