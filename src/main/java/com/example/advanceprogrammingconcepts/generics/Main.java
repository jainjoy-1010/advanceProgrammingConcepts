package com.example.advanceprogrammingconcepts.generics;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        Pair <String,Double> pair1 = new Pair<>();
        pair1.first = "jain";
        pair1.second = 1.0;

        Pair<Double,String> pair2 = new Pair<>();
        pair2.first = 1.0;
        pair2.second = "jain";

        String name = pair2.second;

        HashMap map = new HashMap<>();  // raw datatype or object
        HashMap<String,String> map1 = new HashMap<>(); //  good way

        pair1.doSomething4(new Dog());    // only can do new dog bcoz of generic inheritance

    }
}
