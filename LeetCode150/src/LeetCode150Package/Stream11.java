package LeetCode150Package;

import java.util.*;
import java.util.stream.Collectors;
// Common between Arrays
public class Stream11 {
	public static void main(String[] args) {

        int[] arr1 = {2, 4, 6, 8, 10};
        int[] arr2 = {1, 2, 3, 4, 5, 6};

        Set<Integer> set = Arrays.stream(arr1)
                                 .boxed()
                                 .collect(Collectors.toSet());

        List<Integer> common = Arrays.stream(arr2)
                                     .filter(set::contains)
                                     .boxed()
                                     .collect(Collectors.toList());

        System.out.println(common);
        
        //Approach 2
        List<Integer> common2 =
                Arrays.stream(arr1)
                      .filter(x -> Arrays.stream(arr2).anyMatch(y -> y == x))
                      .boxed()
                      .collect(Collectors.toList());

        System.out.println(common2);
    }
}
