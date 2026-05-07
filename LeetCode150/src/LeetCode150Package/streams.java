package LeetCode150Package;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.*;

public class streams 
{
	 public static void main(String[] args) {
		
		 
		 int arr [] = {1,2,3,4,5,6};
		 
		 Stream<Integer> arrstream = Arrays.stream(arr).boxed();
		 
		 List arrList = arrstream.filter(x->x%2==0).collect(Collectors.toList());
		 
		 
		 int sum = Arrays.stream(arr).sum();
		 System.out.println(sum);
		 
		 
		 
		 List<Integer> l1 = Arrays.asList(1,2,3,4,5,6,13,2,1,23,21,42,5,43,12,54,65,45,4,56,567,667,3);
		 
		 List<Integer> l2 =  l1.stream().filter(x->x%2==0).map(x->x*2).collect(Collectors.toList());
		 
		 System.out.println("before sorting: "+l1);
		 l1 = l1.stream().sorted().collect(Collectors.toList());
		 
		 System.out.println("after sorting: "+l1);
		 
		 l1 = l1.stream().sorted((i1,i2)-> i2.compareTo(i1)).collect(Collectors.toList());
		 
		 int sumValue = l1.stream().mapToInt(Integer::intValue).sum();
		 
		 System.out.println(sumValue);
		 
		 System.out.println("sorting in desc : "+l1);
		 
		 System.out.println("Printing through for each method");
		 
		 l1.forEach(s->System.out.print(s+" "));
		 
		 
		 System.out.println(l2);
		 
		 
		 
		 
	}

}
