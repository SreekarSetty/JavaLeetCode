package LeetCode150Package;

import java.util.*;

// Find 2nd largest 
public class Streams9 {

	 public static void main(String[] args) {

	        int[] arr = {10, 5, 20, 8, 20, 15};

	        Optional<Integer> secondLargest = Arrays.stream(arr)
	                .boxed()                // convert IntStream to Stream<Integer>
	                .distinct()             // remove duplicates
	                .sorted((a, b) -> b - a) // sort in descending order
	                .skip(1)                // skip largest
	                .findFirst();           // get second largest

	        secondLargest.ifPresent(System.out::println);
	    }
}
