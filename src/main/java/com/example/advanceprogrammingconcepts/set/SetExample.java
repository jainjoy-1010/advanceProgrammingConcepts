package com.example.advanceprogrammingconcepts.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetExample {
    public static void main(String[] args) {

        Set<Integer> set1= new HashSet<>();            //random order
        Set<Integer> set2= new LinkedHashSet<>();      //inserted order
        Set<Integer> set3= new TreeSet<>();             // sorted order

        set1.add(51);
        set1.add(123);
        set1.add(456);
        set1.add(789);
        set1.add(518);

        set2.add(51);
        set2.add(123);
        set2.add(456);
        set2.add(789);
        set2.add(518);

        set3.add(51);
        set3.add(123);
        set3.add(456);
        set3.add(789);
        set3.add(518);

        System.out.println(set1);     //random order
        System.out.println(set2);    //inserted order
        System.out.println(set3);   // sorted order
    }

}
