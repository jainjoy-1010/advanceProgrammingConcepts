package com.example.advanceprogrammingconcepts.producerConsumerSemaphore;

import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Consumer implements Runnable{
    private Queue<Object> store;
    private int maxSize;
    private String name;
    Semaphore consumerSemaphore;
    Semaphore producerSemaphore;

    public Consumer(Queue<Object> store,int maxSize,String name,Semaphore consumerSemaphore,Semaphore producerSemaphore) {
        this.store = store;
        this.maxSize = maxSize;
        this.name = name;
        this.consumerSemaphore = consumerSemaphore;
        this.producerSemaphore = producerSemaphore;
    }
    @Override
    public void run() {
        while (true){
            try {
                consumerSemaphore.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("consumer "+ name + " is consuming, store size is "+store.size() );
            if(store.size() > 0){
                store.remove();
            }
            producerSemaphore.release();
        }

    }

}
