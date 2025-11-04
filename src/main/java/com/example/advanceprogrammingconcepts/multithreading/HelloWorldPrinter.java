package com.example.advanceprogrammingconcepts.multithreading;

public class HelloWorldPrinter implements Runnable {
    @Override
    public void run() {
        System.out.println("Hello World Printer" + "printed by "+Thread.currentThread().getName());
    }
}
