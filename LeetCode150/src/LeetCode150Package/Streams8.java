package LeetCode150Package;

import java.util.*;
import java.util.stream.Collectors;

public class Streams8 {

	public static void main(String[] args) {


        String str = "apple";
        str.toCharArray();
        Set<Character> uniqueSet = new HashSet<>();

        boolean result = str.chars()
                .distinct()
                .count() == str.length();
        
        
        String uniqueStr = str.chars().mapToObj(c -> (char)c).distinct().map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println(result);
        System.out.println(uniqueStr);
        
        for(char ch:  str.toCharArray()) {
        	uniqueSet.add(ch);
        }
        System.out.println(uniqueStr);
	}

}
