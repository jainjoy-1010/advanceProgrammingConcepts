package com.example.advanceprogrammingconcepts.polymorphism;

public class Main {
    public static void main(String[] args) {

        //case 1
        Animals a = new Animals();
        a.walk();
        //a.bark();

        //case 2
        Dog d = new Dog();
        d.walk();
        d.bark();

        //case 3
        Animals a2 = new Dog();
        a2.walk(); //This is possible because the Animal class has a walk() function.
        // If the Dog class overrides walk(), the Dog's version will be executed at runtime (this is polymorphism).
        // override means change in dogs implementation from animals.if dog override dog is called

       // a2.bark(); // compiler only knows left side so only get parent properties at compile time but  at run time
        //objects properties are considered bcoz object is made at runtime only ;

        //case 4
        //Dog d2 = new Animals(); not allowed cant store parent in child class;

        // how to understand
        //right side sanm to left side fit avon noka , only child to parent possible.
        //then if fits compiler only knows  leftside so only gets properties of leftside.

    }
}
