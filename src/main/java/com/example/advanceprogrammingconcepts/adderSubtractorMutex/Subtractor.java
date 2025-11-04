package com.example.advanceprogrammingconcepts.adderSubtractorMutex;

import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable {
    Count count;
    Lock lock;

    public Subtractor(Count count, Lock lock) {
        this.lock = lock;
        this.count = count;
    }

    @Override
    public void run() {
        for (int i = 1; i < 100; i++) {
            lock.lock();
            System.out.println(i +"is subtracted");  // we can see random add and sub
            count.count -= i;
            lock.unlock();
        }
    }
}
