package com.example.advanceprogrammingconcepts.adderSubtractorMutex;

import java.util.concurrent.locks.Lock;

public class Adder implements Runnable {
    Count count;
    Lock lock;

    public Adder(Count count, Lock lock) {
        this.count = count;
        this.lock = lock;
    }
    @Override
    public void run() {                     // we can also put lock here by completeing all addition first
        for (int i = 1; i < 100; i++) {
            lock.lock();                       // lock here random addition and sub
            System.out.println(i +"is added");
            count.count += i;
            lock.unlock();
        }
    }
}
