package LeetCode150Package;

import java.util.*;

public class twoSum 
{
	public static void main(String[] args) {
		
		Map<Integer, Integer> count = new HashMap<Integer,Integer>();
		
		int nums[] = {1,2,3,7,4};
		int target = 9;
		
		for(int i=0;i<nums.length;i++) {
			if(!count.containsKey(target-nums[i])) {
				count.put(nums[i], i);
			}
			else {
				System.out.println(i+" "+count.get(target-nums[i]));
			}
		}
	}

}
