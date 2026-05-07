package LeetCode150Package;
import java.util.*;
public class StringOccurance {
	public static void main(String[] args) {
		String str = "aabbbccccddeeffffgggghhh";
		Map<Character,Integer> strocc = new HashMap<Character,Integer>();
		for(int i=0;i<str.length();i++) {
			
			if(strocc.containsKey(str.charAt(i))) {
				strocc.put(str.charAt(i),strocc.get(str.charAt(i))+1);
			}else {
				strocc.put(str.charAt(i), 1);
			}
			
		}
		String result = "";
		for(Character ch:strocc.keySet()) {
			result = result + ch + strocc.get(ch);
		}
		
		System.out.println(result);
		
		
		// Reverse
		

        String input = "a2b3c4d2e2f4g4h3";
        StringBuilder result2 = new StringBuilder();

        for (int i = 0; i < input.length(); i += 2) {
            char ch = input.charAt(i);
            int count = input.charAt(i + 1) - '0';

            for (int j = 0; j < count; j++) {
                result2.append(ch);
            }
        }

        System.out.println(result2.toString());
	}
}
