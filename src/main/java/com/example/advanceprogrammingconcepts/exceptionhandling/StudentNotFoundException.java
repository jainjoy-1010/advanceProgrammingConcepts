package com.example.advanceprogrammingconcepts.exceptionhandling;

public class StudentNotFoundException extends Exception {

    public StudentNotFoundException(String message) {
        super(message);
    }
}
