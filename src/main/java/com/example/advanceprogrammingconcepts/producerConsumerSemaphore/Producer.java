package com.example.advanceprogrammingconcepts.producerConsumerSemaphore;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Producer implements Runnable {
    private Queue<Object> store;
    private int maxSize;
    String name;
    Semaphore consumerSemaphore;
    Semaphore producerSemaphore;

    public Producer(Queue<Object> store,int maxSize,String name,Semaphore consumerSemaphore,Semaphore producerSemaphore) {
        this.store = store;
        this.maxSize = maxSize;
        this.name = name;
        this.consumerSemaphore = consumerSemaphore;
        this.producerSemaphore = producerSemaphore;
    }
    @Override
    public void run() {
        while (true) {
            try {
                producerSemaphore.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if(store.size()<maxSize){
                System.out.println("producer "+ name + " is producing, store size is "+store.size() );
                this.store.add(new Object());  //  this.store  =>  Whenever the Producer thread runs this line,
                // it creates a new object and adds it to the queue (store)
                // that the Producer object holds a reference to.”
            }
            consumerSemaphore.release();

        }
    }
}
