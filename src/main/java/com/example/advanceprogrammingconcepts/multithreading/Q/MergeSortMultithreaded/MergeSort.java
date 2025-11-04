package com.example.advanceprogrammingconcepts.multithreading.Q.MergeSortMultithreaded;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MergeSort implements Callable<List<Integer>> {  // <List<Integer>> is return type of fncton call

    private List<Integer> listToSort;

    MergeSort(List<Integer> listToSort) {
        this.listToSort = listToSort;
    }
    @Override
    public List<Integer> call() throws Exception {

        //base scenario
        if  (listToSort.size() <= 1) {
            return listToSort;
        }

        // divide into 2
        List<Integer> lefthalf = listToSort.subList(0, listToSort.size()/2);
        List<Integer> righthalf = listToSort.subList(listToSort.size()/2, listToSort.size());

        MergeSort  leftmergeSort = new MergeSort(lefthalf);
        MergeSort  rightmergeSort = new MergeSort(righthalf);

        ExecutorService executor = Executors.newCachedThreadPool();
        Future<List<Integer>> leftSortedFuture = executor.submit(leftmergeSort);
        Future<List<Integer>> rightSortedFuture = executor.submit(rightmergeSort);  // future helps to go to next line withot wait

        // now merge the left sorted and right sorted
        List<Integer> leftSorted = leftSortedFuture.get();  //waiting or blocking call
        List<Integer> rightSorted = rightSortedFuture.get();  //waiting or blocking call

        int i=0,j=0;
        List<Integer> sorted = new ArrayList<>();

        while (i<leftSorted.size() && j<rightSorted.size()) {
            if (leftSorted.get(i) < rightSorted.get(j) ) {
                sorted.add(leftSorted.get(i));
                i++;
            }else {
                sorted.add(rightSorted.get(j));
                j++;
            }
        }
        while (i<leftSorted.size()) {
            sorted.add(leftSorted.get(i));
            i++;
        }
        while (j<rightSorted.size()) {
            sorted.add(rightSorted.get(j));
            j++;
        }
        return sorted;
    }
}
