package com.example.advanceprogrammingconcepts.constructors;

public class Client {
        public static void main(String[] args) {
            Student student1 = new Student("hari",5);
            Student student2 = new Student(5,"gee");

            College college = new College("scaler");

            Student student3 = new Student("hari",5,"march",82,college); //shallow or deep according to turned off/on comments in college page

            Student student3copy = new Student(student3); //shallow or deep according to turned off/on comments in college page

            Student student4 = new Student();


        }
    }