package com.example.advanceprogrammingconcepts.adderSubtractorSynchronizedMethod;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Count count = new Count(0);

        Adder adder = new Adder(count);
        Subtractor subtractor = new Subtractor(count);

        Thread adderThread = new Thread(adder);
        Thread subtractorThread = new Thread(subtractor);

        adderThread.start();
        subtractorThread.start();

        adderThread.join();  // this makes code sequential, make the code waits
        subtractorThread.join();  // this makes code sequential, make the code waits

        System.out.println("count : "+ count.getValue());

    }
}
