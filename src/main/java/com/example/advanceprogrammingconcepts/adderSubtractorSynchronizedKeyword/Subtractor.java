package com.example.advanceprogrammingconcepts.adderSubtractorSynchronizedKeyword;

public class Subtractor implements Runnable {
    Count count;

    public Subtractor(Count count) {
        this.count = count;
    }

    @Override
    public void run() {
        for (int i = 1; i < 100000; i++) {
            synchronized (count) {       //synchronized as good as lock
                count.count -= i;
            }

        }
    }
}
