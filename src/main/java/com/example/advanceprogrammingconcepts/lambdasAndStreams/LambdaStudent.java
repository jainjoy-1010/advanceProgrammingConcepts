package com.example.advanceprogrammingconcepts.lambdasAndStreams;

public class LambdaStudent {
    String name;
    int age;
    Double attenance;
    Double psp;

    LambdaStudent(String name, int age, Double attenance, Double psp) {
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
}



