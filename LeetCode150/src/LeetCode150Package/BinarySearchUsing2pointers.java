package LeetCode150Package;

public class BinarySearchUsing2pointers {
	
	public static void main(String[]args) {
		int arr[] = { 1, 2, 4, 5, 7, 8, 10 };
		int searchNumber = 2;
		
		int result = binarySearchSreekar(arr, searchNumber);
		System.out.println(result);
		
	}
	
	public static int binarySearchSreekar(int arr[],int searchNumber) {
		
		int left = 0;
		int right = arr.length-1;
		
		while(right>left) {
			int mid = left + (right-left)/2;
			
			if(arr[mid]==searchNumber) {
				return mid;
			}else if(arr[mid]>searchNumber){
				right = mid-1;
			}else if(arr[mid]<searchNumber) {
				left = mid +1;
			}
		}
		//Not found
				return -1;
		
	}

}
