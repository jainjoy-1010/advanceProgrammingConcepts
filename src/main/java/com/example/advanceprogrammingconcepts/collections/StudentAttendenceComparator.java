package com.example.advanceprogrammingconcepts.collections;

import java.util.Comparator;
import java.util.TreeMap;

public class StudentAttendenceComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        // write the if condition like comparable or write the typecast math trick
        return (int) (o1.getAttenance()-o2.getAttenance());

        

    }
}
