package com.example.advanceprogrammingconcepts.producerConsumerLock;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Queue <Object> store = new ConcurrentLinkedQueue<>();
        int maxSize = 6;


        Producer p1 = new Producer(store,maxSize,"p1");
        Thread t1 = new Thread(p1);
        t1.start();

        Producer p2 = new Producer(store,maxSize,"p2");
        Thread t2 = new Thread(p2);
        t2.start();

        Producer p3 = new Producer(store,maxSize,"p3");
        Thread t3 = new Thread(p3);
        t3.start();

        Producer p4 = new Producer(store,maxSize,"p4");
        Thread t4 = new Thread(p4);
        t4.start();

        Producer p5 = new Producer(store,maxSize,"p5");
        Thread t5 = new Thread(p5);
        t5.start();


        Consumer c1 = new Consumer(store,maxSize,"c1");
        Thread t6 = new Thread(c1);
        t6.start();

        Consumer c2 = new Consumer(store,maxSize,"c2");
        Thread t7 = new Thread(c2);
        t7.start();

        Consumer c3 = new Consumer(store,maxSize,"c3");
        Thread t8 = new Thread(c3);
        t8.start();

        Consumer c4 = new Consumer(store,maxSize,"c4");
        Thread t9 = new Thread(c4);
        t9.start();

        Consumer c5 = new Consumer(store,maxSize,"c5");
        Thread t10 = new Thread(c5);
        t10.start();

        Consumer c6 = new Consumer(store,maxSize,"c6");
        Thread t11 = new Thread(c6);
        t11.start();

        Consumer c7 = new Consumer(store,maxSize,"c7");
        Thread t12 = new Thread(c7);
        t12.start();

    }
}

             /// here only the store size is max 7
             ///