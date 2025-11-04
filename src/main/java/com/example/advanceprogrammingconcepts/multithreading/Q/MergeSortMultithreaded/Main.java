package com.example.advanceprogrammingconcepts.multithreading.Q.MergeSortMultithreaded;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> listToSort = Arrays.asList(1, 4, 8, 10, 5, 3, 6, 8, 7, 2);

        ExecutorService executorService = Executors.newCachedThreadPool();
        MergeSort mergeSort = new MergeSort(listToSort);
        Future<List<Integer>> sortedlistFuture = executorService.submit(mergeSort);

        List<Integer> sortedList = sortedlistFuture.get();

        System.out.println(sortedList);

    }
}
