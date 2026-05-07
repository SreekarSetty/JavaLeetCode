package LeetCode150Package;
import java.util.*;

public class NextGreaterElementMonotonicStack {
	
	public static int[] nextGreater(int[] arr) {
		
		int n=arr.length;
		int[] result = new int[n];
		
		Stack<Integer> stack = new Stack<>();
		for(int i=n-1;i>=0;i--) {
			
			//Remove elements smaller than or equal to current
			while(!stack.isEmpty() && stack.peek()<=arr[i]) {
				stack.pop();
			}
			
			//if Stack is empty , no greater element
			if(stack.isEmpty()) {
				result[i] = -1;
			}else {
				result[i] = stack.peek();
			}
			
			//Push Current Element
			stack.push(arr[i]);
		}
		
		return result;
	}
	
	public static void main(String[]args) {
		int[]arr = {4,5,2,10,8};
		System.out.println(Arrays.toString(nextGreater(arr)));
	}

}
