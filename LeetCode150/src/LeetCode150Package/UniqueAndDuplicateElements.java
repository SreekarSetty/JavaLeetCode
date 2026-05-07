package LeetCode150Package;
import java.util.*;
public class UniqueAndDuplicateElements {
	
	public static void main(String[] args) {
		
		int[] arr = {1,1,1,2,2,5,4,6,6,6,8};
		List<Integer> unique = new ArrayList<>();
		List<Integer> duplicate = new ArrayList<>();
		HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
		
		for(int i=0;i<arr.length;i++) {
			if(map.containsKey(arr[i])) {
				map.put(arr[i], map.get(arr[i])+1);
			}else {
				map.put(arr[i], 1);
			}
		}
		
		for(int i:map.keySet()) {
			if(map.get(i)==1) {
				unique.add(i);
			}else {
				duplicate.add(i);
			}
			
		}
		
		System.out.println(unique);
		System.out.println(duplicate);
	}

}
