package LeetCode150Package;
import java.util.*;

public class NextGreaterElement {

	public static void main(String[] args) {
		int arr[] = {4,12,5,3,1,2,5,3,1,2,4,6};
		
		int result[] = new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			int nextGreaterElement =-1;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]>arr[i]) {
					nextGreaterElement = arr[j];
					break;
				}
				
			}
			result[i] = nextGreaterElement;
		}
		
		System.out.println(Arrays.toString(result));
	}
	
	
}
