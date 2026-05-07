package SlidingWindow;
import java.util.*;
public class LongestSubStringWithOutRepeatingCharacters {

	public static void main(String[] args) {

		// String = "pwwkewxpw"
		// Longest substring without repeating characters - kewxp

//		So first we need to create 2 pointers 
//		left and right -- both initialised to 0
//		Have a hash set -- hash set does not allow duplicates
//		
//		Now we need to pass right character of string to hash set until we find duplicate
//		once we find duplicate we need to remove all the characters before duplicated character also
//		For removing use left pointer

		
		String str = "pwwkewxpw";
		System.out.println("Hello");
		int maxlength = lengthOfLongestSubstring(str);
		System.out.println("Hello");
		System.out.println(maxlength);
	}

	private static int lengthOfLongestSubstring(String str) {
		// TODO Auto-generated method stub
		
		Set<Character> charSet = new HashSet<Character>();
		int left = 0;
		int maxLength =0;
		
		for(int right=0;right<str.length();right++) {
			
			while(charSet.contains(str.charAt(right))) {
				charSet.remove(str.charAt(left));
				left++;
			}
			
			charSet.add(str.charAt(right));
			maxLength = Math.max(maxLength, right-left+1);
		}
		return maxLength;
	}

}
