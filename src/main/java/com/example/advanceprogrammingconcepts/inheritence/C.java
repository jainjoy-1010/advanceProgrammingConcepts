package com.example.advanceprogrammingconcepts.inheritence;

public class C extends B{
    int c;
    C(){
        super(7);
        System.out.println("C");
    }
    C(int c){
        super(5);
        this.c=c;
    }
}
