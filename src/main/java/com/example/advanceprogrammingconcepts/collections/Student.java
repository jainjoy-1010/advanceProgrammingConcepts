package com.example.advanceprogrammingconcepts.collections;

public class Student implements Comparable<Student> {
    String name;
    int age;
    Double attenance;
    Double psp;

    Student(String name, int age, Double attenance, Double psp) {
        this.name = name;
        this.age = age;
        this.attenance = attenance;
        this.psp = psp;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Double getAttenance() {
        return attenance;
    }

    public void setAttenance(Double attenance) {
        this.attenance = attenance;
    }

    public Double getPsp() {
        return psp;
    }

    public void setPsp(Double psp) {
        this.psp = psp;
    }

    //if compareTo returns -ve value, then this object is smaller than other object
    //if compareTo returns +ve value, then this object is greater than other object
    // if compareTo return 0, then both equal
    @Override
    public int compareTo(Student other) {

        return (int) (this.psp - other.psp);     // maths trick instead of below statement
                                                 // math trick to get - ve , +ve and 0 value

//        if (this.psp > other.psp) {
//            return 1;
//        }else if (this.psp < other.psp) {
//            return -1;
//        }else
//        return 0;
    }
}
