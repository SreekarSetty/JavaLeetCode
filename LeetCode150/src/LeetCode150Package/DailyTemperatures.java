package LeetCode150Package;
import java.util.*;
public class DailyTemperatures {
	
	public static void main(String[] args) {
		int[] arr = {73,74,75,71,69,72,76,73};
		int result[] = new int[arr.length];
		for(int i=0;i<arr.length;i++) {
			int count =0;
			for(int j=i+1;j<arr.length-1;j++) {
				if(arr[j]>arr[i]) {
					count = j-i;
					break;
				}
				
			}
			result[i] = count;
		}
		
		System.out.println(Arrays.toString(result));
	}

}
