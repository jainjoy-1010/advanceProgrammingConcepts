package com.example.advanceprogrammingconcepts.multithreading.Q.NumberPrinter;

public class Client {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            NumberPrinter task = new NumberPrinter(i);
            Thread t = new Thread(task);
            t.start();
        }
    }
}//if we run this we can see the threads 0 to 99 for 100 numbers.
