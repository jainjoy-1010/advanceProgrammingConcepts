package com.example.advanceprogrammingconcepts.multithreading;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World Printer" + "printed by "+Thread.currentThread().getName());  //printed by main thread

        HelloWorldPrinter task = new HelloWorldPrinter();
        Thread t = new Thread(task);  // printed by thread 0;
        t.start(); // start method will internally call the run method;

        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());
        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());
        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());
        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());
        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());
        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());
        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());
        System.out.println("Bye World Printer" + "printed by "+Thread.currentThread().getName());

        // by this we can see first hello wrld alwys come firsr
        // then threads can come anywhere in btw as it occurs parallely
        // if doubt c class


    }
}
