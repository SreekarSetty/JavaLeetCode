package LeetCode150Package;
import java.util.*;
import java.util.stream.*;

public class streams3 {

	public static void main(String[]args) {
		List<Integer> l1 = Arrays.asList(1,2,3,3,4,5,5,6,5,4,6);
		
		
		System.out.println(l1.stream().distinct().collect(Collectors.toList()));
		
		
		
	}
}
