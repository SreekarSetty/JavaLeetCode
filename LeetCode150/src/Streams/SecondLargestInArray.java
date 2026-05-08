package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.OptionalInt;

public class SecondLargestInArray {
	public static void main(String[]args) {
		int arr[] = {1,2,3,5,32,43,54,65};
		
		Optional<Integer> secondLargest = Arrays.stream(arr)
	            .distinct()                           // Remove duplicates
	            .boxed()                              // Convert int to Integer
	            .sorted(Comparator.reverseOrder())    // Sort descending
	            .skip(1)                              // Skip the largest element
	            .findFirst();                         // Get the next element

		 secondLargest.ifPresent(System.out::println); // Output: 15
	}

}
