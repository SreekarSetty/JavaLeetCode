package LeetCode150Package;

import java.util.*;

public class ValidParenthesis {
	
	public static void main(String[]args) {
		String s = "(){[]";
		System.out.println(isValidParenthsis(s));
		
	}

	private static Boolean isValidParenthsis(String s) {
		// TODO Auto-generated method stub
		
		Stack<Character> st = new Stack<Character>();
		for(int i=0;i<s.length();i++) {
			Character ch = s.charAt(i);
			if(ch=='}'||ch==')'||ch==']') {
				st.pop();
			}else {
				st.push(ch);
			}
		}
		if(st.isEmpty()) {
			return true;
		}else {
			return false;
		}
		
	}

}
