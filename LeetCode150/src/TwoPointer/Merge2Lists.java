package TwoPointer;


import java.util.*;
public class Merge2Lists {
	
	public static void main(String[] args) {
		
		int[] arr1 = {1,5,6,7,8};
		int[] arr2 = {2,9,10,12,15};
		
		int i=0,j=0;
		
		List<Integer> result = new ArrayList<>();
		
		while(i<arr1.length && j<arr2.length) {
			if(arr1[i]<arr2[j]) {
				result.add(arr1[i]);
				i++;
			}else {
				result.add(arr2[j]);
				j++;
			}
		}
		
		while(i < arr1.length) {
			result.add(arr1[i]);
			i++;
		}
		
		while(j<arr2.length) {
			result.add(arr2[j]);
			j++;
		}
		
		System.out.println(result);
		
		
	}

}
