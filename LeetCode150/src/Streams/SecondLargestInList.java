package Streams;

import java.util.*;

public class SecondLargestInList {

	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

		Optional<Integer> secondLargest = l1.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		
		
		secondLargest.ifPresent(System.out::println);

	}

}
