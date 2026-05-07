package LeetCode150Package;
import java.util.*;
import java.util.stream.IntStream;
public class Streams10 {
	public static void main(String[] args) {

        int[] arr1 = {2, 4, 6, 7, 9};
        int[] arr2 = {5, 8, 10, 12};

        int[] mergedArray = IntStream
                .concat(Arrays.stream(arr1), Arrays.stream(arr2))
                .sorted()
                .toArray();

        System.out.println(Arrays.toString(mergedArray));
    }
}
