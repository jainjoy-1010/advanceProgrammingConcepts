package com.example.advanceprogrammingconcepts.exceptionhandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExceptionClient {

    public static int divide (int a, int b){
        return a / b;
    }
    public static void readFile(String fileName) throws FileNotFoundException {   //throws means we pass the exception to the one who calls, means in main
        File file = new File(fileName);
        FileReader fileReader = new FileReader(file);
    }
    public void doSomething(int x){   // example of error due to stack overflow, cannot be handled. should restart
        System.out.println("doSomething");
        doSomething(x*x);
    }

    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try {                                //if we didn't use try catch , the code stop here and hello world won't execute
            System.out.println(divide(a, b));
            readFile("abc.text");
            // if any of the line caught exception in try block the others won't execute
            // this won't work if an exception is caught for any before line in try block
        }catch (ArithmeticException e){   // only the same exception or parent can be passed here, look the exception hierarchy
            System.out.println("please dont use 0");
        }catch (FileNotFoundException e){
            System.out.println("file not found");
        }catch (Exception e){
            System.out.println("some exceptions occured ");
        }finally {
            System.out.println("final");
            // always work if exception occurs or not no matter,
        }

        System.out.println("hello world");

    }
}
