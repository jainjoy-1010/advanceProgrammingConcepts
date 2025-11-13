package com.example.advanceprogrammingconcepts.lambdasAndStreams;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class StreamsClient {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(5);
        list.add(8);
        list.add(4);
        list.add(12);
        list.add(7);
        list.add(3);

        //filter the odd elemets from the list

        Stream<Integer> stream = list.stream();
        // Predicate<Integer> predicate = (x) -> x % 2 == 1;                 //If your stream is a Stream<Integer>, then the Predicate type must be Predicate<Integer>
        List<Integer> output =  stream.filter( (x) -> x%2==1).toList();   // filter is expecting a predicate , predicate is funtional interface so used lambda here
                                                 // integer x represents each element of the list, one at a time. , if true condition then add ,else remove
                                                // .tolist is like .get for fetching and also closes the stream, stream is a flow.    // if closed only it will work

        System.out.println(output);
        System.out.println(list);

        //Q.2   filter even number and get square of those numbers.
        // Stream<Integer> stream2 = list.stream();                                          // new Stream if needed
        List<Integer> output2 =  list.stream().filter( (data) -> data%2==0)   //  write list.stream for previous one or take new Stream
                .map(data -> data*data)
                .toList();
        //actually stream is a for loop and filter is the condition

        System.out.println(output2);

        //to understand how it works // above same but print statemnts addded
        Optional<Integer> output3 = list.stream().filter((data) -> {
            System.out.println("Filtering " +data);
            return data % 2 == 0;
        })
                .map(data -> {
                    System.out.println("Mapping " +data);
                    return data * data;
                })
                .findFirst();   // eager fnction . it stops when the first value is find dont iterate over all.
                                 // .filter and .map is lazy they are actuvated bcoz of eager fnction.
                                  // check notebook

        System.out.println(output3);




    }
}
