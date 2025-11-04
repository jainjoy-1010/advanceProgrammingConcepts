package com.example.advanceprogrammingconcepts.constructors;

public class Student {

    String name;
    int age;
    String batch;
    int psp;
    College college;

    Student (String name,int age,String batch,int psp,College college){
        this.name=name;
        this.age=age;
        this.batch=batch;
        this.psp=psp;
        this.college=college;
    }
    Student (String name,int age){
        this.name=name;
        this.age=age;
    }
    Student (int psp ,String batch){
        this.psp=psp;
        this.batch=batch;
    }

    Student(){

    }

//    copy constructor => shallow copy

//    Student(Student student){
//        this.name=student.name;
//        this.age=student.age;
//        this.batch=student.batch;
//        this.psp=student.psp;
//        this.college = student.college;  // just copies the reference
//    }


    //copy constructor => deep copy
    Student(Student student){
        this.name=student.name;
        this.age=student.age;
        this.batch=student.batch;
        this.psp=student.psp;
        this.college = new College(student.college);
    }
}
