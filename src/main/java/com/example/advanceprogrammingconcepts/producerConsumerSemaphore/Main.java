package com.example.advanceprogrammingconcepts.producerConsumerSemaphore;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Queue <Object> store = new ConcurrentLinkedQueue<>();
        int maxSize = 7;
        Semaphore producerSemaphore = new Semaphore(maxSize);
        Semaphore consumerSemaphore = new Semaphore(0);

        Producer p1 = new Producer(store,maxSize,"p1",producerSemaphore,consumerSemaphore);
        Thread t1 = new Thread(p1);
        t1.start();

        Producer p2 = new Producer(store,maxSize,"p2",producerSemaphore,consumerSemaphore);
        Thread t2 = new Thread(p2);
        t2.start();

        Producer p3 = new Producer(store,maxSize,"p3",producerSemaphore,consumerSemaphore);
        Thread t3 = new Thread(p3);
        t3.start();

        Producer p4 = new Producer(store,maxSize,"p4",producerSemaphore,consumerSemaphore);
        Thread t4 = new Thread(p4);
        t4.start();

        Producer p5 = new Producer(store,maxSize,"p5",producerSemaphore,consumerSemaphore);
        Thread t5 = new Thread(p5);
        t5.start();


        Consumer c1 = new Consumer(store,maxSize,"c1",producerSemaphore,consumerSemaphore);
        Thread t6 = new Thread(c1);
        t6.start();

        Consumer c2 = new Consumer(store,maxSize,"c2",producerSemaphore,consumerSemaphore);
        Thread t7 = new Thread(c2);
        t7.start();

        Consumer c3 = new Consumer(store,maxSize,"c3",producerSemaphore,consumerSemaphore);
        Thread t8 = new Thread(c3);
        t8.start();

        Consumer c4 = new Consumer(store,maxSize,"c4",producerSemaphore,consumerSemaphore   );
        Thread t9 = new Thread(c4);
        t9.start();

        Consumer c5 = new Consumer(store,maxSize,"c5",producerSemaphore,consumerSemaphore);
        Thread t10 = new Thread(c5);
        t10.start();

        Consumer c6 = new Consumer(store,maxSize,"c6",producerSemaphore,consumerSemaphore);
        Thread t11 = new Thread(c6);
        t11.start();

        Consumer c7 = new Consumer(store,maxSize,"c7",producerSemaphore,consumerSemaphore );
        Thread t12 = new Thread(c7);
        t12.start();

    }
}

             /// even though the store size is 7 we can see 8 9 and 10 bcoz of multiple threads accesses the if block
             /// no lock key setted