package LeetCode150Package;
import java.util.*;
public class MinStack {

	public static void main(String[] args) {
		int[] arr = {1,5,-3,8,-1,10,-99};
		Stack<Integer> s1 = new Stack<Integer>();
		Stack<Integer> s2 = new Stack<Integer>();
		for(int i=0;i<arr.length;i++) {
			s1.push(arr[i]);
			if(s2.isEmpty()) {
				s2.push(arr[i]);
			}
			else if(s2.peek()>arr[i]) {
				s2.push(arr[i]);
			}
		}
		System.out.println(s2.peek());
	}
}
