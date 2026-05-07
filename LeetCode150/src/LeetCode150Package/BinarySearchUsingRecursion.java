package LeetCode150Package;

public class BinarySearchUsingRecursion {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 4, 5, 7, 8, 10 };
		int searchNumber = 11;
		int left = 0;
		int right = arr.length - 1;

		int result = binarySearchSreekar(arr, searchNumber, left, right);
		System.out.println(result);

	}

	public static int binarySearchSreekar(int arr[], int searchNumber, int left, int right) {

		// Not found scenario

		if (left > right) {
			return -1;
		}

		int mid = left + (right - left) / 2;

		if (arr[mid] == searchNumber) {
			return mid;
		} else if (arr[mid] > searchNumber) {
			right = mid - 1;
			return binarySearchSreekar(arr, searchNumber, left, right);
		} else {
			left = mid + 1;
			return binarySearchSreekar(arr, searchNumber, left, right);
		}

	}

}
