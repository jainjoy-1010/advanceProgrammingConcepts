package com.example.advanceprogrammingconcepts.adderSubtractorSynchronizedMethod;

public class Count {
    public int count ;

    public Count(int count) {
        this.count = count;
    }

    public synchronized void incValue(int x) {
        this.count  = this.count + x;
    }

    public synchronized int getValue(){
        return count;
    }
}
