package LeetCode150Package;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Streams5 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Sam", "Sree", "kar", "etty", "omi");

		List<String> filteredNames = names.stream().
				filter(x -> x.startsWith("S")).collect(Collectors.toList());

		System.out.println(filteredNames);
	}

}
