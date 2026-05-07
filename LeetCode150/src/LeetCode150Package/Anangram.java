package LeetCode150Package;

import java.util.Arrays;

public class Anangram 
{
	public static void main(String[] args) {
		String s1 = "cat";
		String s2 = "tacn";
		
		
		char[] s1arr = s1.toCharArray();
		char[] s2arr = s2.toCharArray();
		
		Arrays.sort(s1arr);
		Arrays.sort(s2arr);
		
		String s1ana = String.valueOf(s1arr);
		String s2ana = String.valueOf(s2arr);
		

		if(s1ana.equalsIgnoreCase(s2ana))
		{
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}

}
