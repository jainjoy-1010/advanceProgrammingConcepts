package com.example.advanceprogrammingconcepts.constructors;

public class College {
    String collegeName;
    Address address;

    College (String collegeName){
        this.collegeName = collegeName;
    }

    College(College  college){
        this.collegeName = college.collegeName;
        this.address = new Address(college.address);
    }
}
