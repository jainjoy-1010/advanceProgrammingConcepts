package com.example.advanceprogrammingconcepts.lambdasAndStreams;

import com.example.advanceprogrammingconcepts.collections.Student;

import java.util.*;

public class LambdaClient {
    public static void main(String[] args) {
        Runnable runnable = () -> {
            System.out.println("Hello World");
        };
        Thread thread = new Thread(runnable);
        thread.start();

        // actually in thread lecture class we called the run method through diff class, but here we use lambda
        // as lamba we dont want to create new class , show the reference
        // () -> {} this is syntax of lambda , as its functional interface so only 1 method


        Runnable runnable2 = () -> {
            System.out.println("Bye World");
        };  // actually if we don't use lamba we are forced to use separate classes for implementing run method
            // here by giving another reference we can have multiple run method using lambda
        Thread thread2 = new Thread(runnable2);
        thread2.start();

        // or we can also direclty add the print statement like
        Thread thread3 = new Thread(() -> {
            System.out.println("Hello World");    // its runnable itself added it directly
        });
        thread3.start();


        // eg for comparator interface which only has 1 abstract fnctin compare(X,Y);
        LambdaStudent s1 = new LambdaStudent("jain",26,42.0,48.0);
        LambdaStudent s2 = new LambdaStudent("hari",27,75.0,62.0);
        LambdaStudent s3 = new LambdaStudent("rob",28,84.0,30.0);
        LambdaStudent s4 = new LambdaStudent("cris",29,32.0,74.0);
        LambdaStudent s5 = new LambdaStudent("aby",24,78.0,15.0);

        List<LambdaStudent> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);

        Comparator<LambdaStudent> comparator = (o1,o2)->{
            return (int) (o1.getPsp()-o2.getPsp());
        };
        //Comparator<LambdaStudent> comparator = (o1,o2) -> (int) (o1.getPsp()-o2.getPsp());
        // modifications are no culry bracket in needed if 1 line of code, also return statemnt no need



        Collections.sort(students, comparator);
        // for comparator lecture we actually made a class for different types of custom comparator,here use lambda





    }
}

