package LeetCode150Package;
import java.util.*;

public class towSumSorted 
{
	public static void main(String[]args) {
		int arr[] = {-5,-2,3,4,7};
		int target = 1;
		
		int[] results = twoSumSortedMethod(arr,target);
		
		System.out.println("["+results[0]+","+results[1]+"]");
		
		
	}

	private static int[] twoSumSortedMethod(int[] arr, int target) {
		// TODO Auto-generated method stub
		int left = 0;
		int right = arr.length -1;
		
		while(right>left) {
			if(arr[left]+arr[right] == target) {
				return new int[] {left,right};
			}else if(arr[left]+arr[right]>target) {
				right--;
			}else if(arr[left]+arr[right]<target) {
				left++;
			}
		}
		return new int[] {-1,-1};
		
		
	}
	

}
