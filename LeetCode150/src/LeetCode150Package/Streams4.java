package LeetCode150Package;

import java.util.*;
import java.util.stream.Collectors;


public class Streams4 {
	public static void main(String[] args) {
		
		
		List<Integer> l1 = Arrays.asList(1,3,5,4,8,9,6,4,7,8,5,2,3,5,1,4,4,4,4,4);
		
		l1.stream().distinct().forEach(System.out::print);
		
		String result = l1.stream()
                .distinct()
                .map(String::valueOf)   // Convert Integer → String
                .collect(Collectors.joining(","));
		
		System.out.println(result);
		
		
	}

}
