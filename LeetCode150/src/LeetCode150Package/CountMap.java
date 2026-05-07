package LeetCode150Package;


import java.util.*;

public class CountMap {
	
	
	public static void main(String[]args) {
		
		Map<Integer,Integer> countMap = new HashMap<Integer,Integer>();
		
		List<Integer> listOfNumbers = Arrays.asList(100,101,12,100,101);
		
		for(int i:listOfNumbers) {
			if(countMap.containsKey(i)) {
				countMap.put(i,countMap.get(i)+1);
			}else {
				countMap.put(i,1);
			}
		}
		
		System.out.println(countMap);
		
		
		
		
	}

}
