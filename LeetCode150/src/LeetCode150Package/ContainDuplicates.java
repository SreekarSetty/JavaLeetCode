package LeetCode150Package;
import java.util.*;

public class ContainDuplicates {

	public static void main(String[] args) {
		
		
		
		
		int nums[] = {1,2,3,54,4};
		boolean flag = false;
		
		Set<Integer> s1 = new HashSet<Integer>();
		for(int i =0;i< nums.length;i++)
		{
			if(s1.contains(nums[i]))
			{
				flag = true;
				System.out.println("nums has duplicates");
				break;
				
			}
			else {
				s1.add(nums[i]);	
			}
			
		}
		if(!flag)
		System.out.println("Nums do not have duplicates");
		
		
	}

}
