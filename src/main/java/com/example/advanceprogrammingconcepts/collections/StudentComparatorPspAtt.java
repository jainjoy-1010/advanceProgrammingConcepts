package com.example.advanceprogrammingconcepts.collections;

import java.util.Comparator;

public class StudentComparatorPspAtt implements Comparator<Student>
{
    @Override
    public int compare(Student o1, Student o2) {
        int markso1 = (int) (.6* o1.getPsp() + .4* o1.getAttenance());
        int markso2 = (int) (.6* o2.getPsp() + .4* o2.getAttenance());
        return markso1-markso2; // math trick to get - ve , +ve and 0 value
    }
}
