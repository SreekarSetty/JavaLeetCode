package LeetCode150Package;

import java.util.*;
public class COgTest {
	
	public static void main(String[] args) {
		List<String> randomList =  
				new ArrayList<>(Arrays.asList("flower", "flowing", "flies", "fly"));
		
				String commonLetter = "";
				for(int i=0;i<randomList.size()-1;i++) {
					String word = randomList.get(i);
					String nextWord = randomList.get(i+1);
					
					for(int j=0;j<word.length();j++) {
						char ch = word.charAt(j);
						if(nextWord.contains(String.valueOf(ch))&& !commonLetter.contains(String.valueOf(ch))) {
							commonLetter = commonLetter+ word.charAt(j);
							System.out.println(commonLetter);
						}
					}
				}
				
				System.out.println(commonLetter);
		

		 
	}

}
