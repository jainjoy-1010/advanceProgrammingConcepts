package com.example.advanceprogrammingconcepts.collections;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Client  {
    public static void main(String[] args) {
        Student s1 = new Student("jain",26,42.0,48.0);
        Student s2 = new Student("hari",27,75.0,62.0);
        Student s3 = new Student("rob",28,84.0,30.0);
        Student s4 = new Student("cris",29,32.0,74.0);
        Student s5 = new Student("aby",24,78.0,15.0);

        List<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);

        Collections.sort(students,new StudentComparatorPspAtt()); // pass which comparator we needed here
        //students is default and must
        //this line needs to work need class to implement comparable
        // and also  Collections.sort(students); internally calls compareTo
        // so if we want ti sort objs of a class, make class implement comparable,then compareTo function,then do Collections.sort(students);

        for(Student student : students){
            System.out.println(student.name);
        }


    }

}
