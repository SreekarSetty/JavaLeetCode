package LeetCode150Package;

import java.util.*;
import java.util.stream.Collectors;

// You are given a String which has a sentence and you need to find out the
//frequency of each word in that String using Streams
public class Streams2 {

	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Sentence");
		String sentence = sc.nextLine();
		
		Map<String, Long> wordCount = Arrays.stream(sentence.split(" ")) // Split by spaces
                .map(word -> word.replaceAll("[^a-zA-Z]", "").toLowerCase()) // other than alphabets just replace them with empty characters
                .filter(word -> !word.isEmpty()) // Remove empty words
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));
		
		 wordCount.forEach((word, count) -> 
         System.out.println(word + " -> " + count));
	
		
	}
}
