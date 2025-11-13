package com.example.advanceprogrammingconcepts.generics;

import java.util.List;

public class Pair <X,Y>
{
     X first;
     Y second;


     // generic methods
     public  <Z> void doSomething1 (Z input){             //new datatype specifically for function
        return ;
     }

    public  <Z , T> Z doSomething2 (Z input,T input2){
        return input;
    }
    // <Z , T>   is generics syntax sugar
    // Z is return type
    // doSomething (Z input,T input2)  is 2 params if needed , 1 param also possible


    public void doSomething3 (X input){
        return ;
    }
    // no need of syntax sugar bcoz already defined in class


    // called upperbound , will notextend an class which animal extends , nothing above animal
    public <Z extends Animal > void doSomething4 (Z input){
        return ;     // generics with inheritance only child of animal can be passed to Z,
                     // dog ok , car not ok
    }


    //lowerbound ,nothing below animal
    public void doSomething5 (List<? super Animal> animals){
    return ;  // doubt not sure
    }


    // only string allowed normaly used
    public void doSomething5 (String input){
        return ;
    }

    public void doSomething6 (List <? extends Animal > input){
         return ;    // ? is same as E,F,X anything as we used above , so dont want mention in starting
                    //   List of objects which extends animal only supported here ie, only dog allowed
    }


}

