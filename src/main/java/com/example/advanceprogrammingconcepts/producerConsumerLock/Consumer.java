package com.example.advanceprogrammingconcepts.producerConsumerLock;

import java.util.Queue;

public class Consumer implements Runnable{
    private Queue<Object> store;
    private int maxSize;
    private String name;

    public Consumer(Queue<Object> store,int maxSize,String name ) {
        this.store = store;
        this.maxSize = maxSize;
        this.name = name;
    }
    @Override
    public void run() {
        while (true){
            synchronized (store){
                if(store.size() > 0){
                    System.out.println("consumer "+ name + " is consuming, store size is "+store.size() );
                    store.remove();
                }
            }

        }

    }

}
