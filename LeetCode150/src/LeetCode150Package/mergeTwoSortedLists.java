package LeetCode150Package;

import java.util.*;
public class mergeTwoSortedLists {
	
	public static void main(String[]args) {
		int arr1[] = {-3,2,3,5,10};
		int arr2[] = {-10,-1,7,10};
		
		int result[] = merge(arr1,arr2);
		System.out.println("Results are: "+Arrays.toString(result));
	}

	private static int[] merge(int[] arr1, int[] arr2) {
		int p1=0;
		int p2 = 0;
		int p3 = 0;
		int newArraylength = arr1.length+arr2.length;
		int result[]= new int[newArraylength];
		
		while(p1<arr1.length&&p2<arr2.length) {
			if(arr1[p1]<=arr2[p2]) {
				result[p3] = arr1[p1];
				p1++;
				p3++;
			}else if(arr2[p2]<=arr1[p1]) {
				result[p3] = arr2[p2];
				p2++;
				p3++;
			}
	
		}
		// Copy remaining elements
	    while (p1 < arr1.length) {
	        result[p3++] = arr1[p1++];
	    }

	    while (p2 < arr2.length) {
	        result[p3++] = arr2[p2++];
	    }
		return result;
	}

}
