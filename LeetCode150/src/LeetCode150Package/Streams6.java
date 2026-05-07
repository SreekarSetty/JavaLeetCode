package LeetCode150Package;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Streams6 {

	public static void main(String[] args) {
		String str = "Sreekar";

		Map<Character, Long> map = str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		System.out.println(map);

//		Method 2

		Map<Character, Long> map2 = str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		
		
		System.out.println(map2);
	}

}
