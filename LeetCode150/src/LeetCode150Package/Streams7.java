package LeetCode150Package;

import java.util.*;
import java.util.stream.Collectors;

public class Streams7 {

	public static void main(String[] args) {

        String str = "JaVa";

        String result = str.chars()
                .mapToObj(c -> (char) c)
                .map(c -> Character.isLowerCase(c) 
                        ? Character.toUpperCase(c) 
                        : Character.toLowerCase(c))
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println(result);
	}
}
