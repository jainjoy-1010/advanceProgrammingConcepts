package com.example.advanceprogrammingconcepts.producerConsumerLock;

import java.util.Queue;

public class Producer implements Runnable {
    private Queue<Object> store;
    private int maxSize;
    String name;

    public Producer(Queue<Object> store,int maxSize,String name ) {
        this.store = store;
        this.maxSize = maxSize;
        this.name = name;
    }
    @Override
    public void run() {
        while (true) {
            synchronized (store) {
                if(store.size()<maxSize){
                    System.out.println("producer "+ name + " is producing, store size is "+store.size() );
                    this.store.add(new Object());  //  this.store  =>  Whenever the Producer thread runs this line,
                    // it creates a new object and adds it to the queue (store)
                    // that the Producer object holds a reference to.”

                }
            }

        }
    }
}
