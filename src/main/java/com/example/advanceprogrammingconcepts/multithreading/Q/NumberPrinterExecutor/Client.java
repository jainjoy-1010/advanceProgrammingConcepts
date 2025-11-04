package com.example.advanceprogrammingconcepts.multithreading.Q.NumberPrinterExecutor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Client {  //client is creating threads
    public static void main(String[] args) {
        // ExecutorService executor = Executors.newFixedThreadPool(10); // fixed 10 threads
        ExecutorService executor = Executors.newCachedThreadPool(); // if thread free it do work , if not create new thread
        for (int i = 1; i <= 100; i++) {
            NumberPrinterExecutor numberPrinter = new NumberPrinterExecutor(i);
            executor.execute(numberPrinter);
            //one of the thread from the pool supposed to take up task form wait queue whenever it becomes free
        }
    }
}// if we run this we can only see the threads less than 10.
