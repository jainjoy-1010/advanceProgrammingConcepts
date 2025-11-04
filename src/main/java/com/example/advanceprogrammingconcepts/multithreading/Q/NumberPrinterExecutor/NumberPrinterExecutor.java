package com.example.advanceprogrammingconcepts.multithreading.Q.NumberPrinterExecutor;


// to print num 1 to 100;
public class NumberPrinterExecutor implements Runnable {

    private int x;

    NumberPrinterExecutor(int x) {
        this.x = x;
    }

    @Override
    public void run() {
        System.out.println(x + " printed by thread "+Thread.currentThread().getName());
    }
}
