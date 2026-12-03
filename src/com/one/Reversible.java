package com.one;

public interface Reversible {
    default void process(){
        System.out.println("processing payment Reversal...");
    }
}
