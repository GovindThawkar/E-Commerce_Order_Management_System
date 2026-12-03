package com.one;

public interface Refundable {
    default void process(){
        System.out.println("Processing Refund");
    }
}
