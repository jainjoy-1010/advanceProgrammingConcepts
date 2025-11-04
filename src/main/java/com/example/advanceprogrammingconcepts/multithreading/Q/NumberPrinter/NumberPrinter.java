package com.example.advanceprogrammingconcepts.multithreading.Q.NumberPrinter;


// to print num 1 to 100;
public class NumberPrinter implements Runnable {

     private int x;

    public NumberPrinter(int x) {
        this.x = x;
    }

    @Override
    public void run() {
        System.out.println(x + " printed by " + Thread.currentThread().getName());
    }
}
