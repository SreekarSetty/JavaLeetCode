package SlidingWindow;

public class SumEqualsTarget {

	public static void main(String[] args) {
		int[] arr = { 1, 1, 1, 1, 3, 2 };

		int k = 3;

		System.out.println(countSubarrays(arr, k));
	}

	public static int countSubarrays(int[] arr, int k) {

		int sum = 0;
		int count = 0;

		// First window
		for (int i = 0; i < k; i++) {
			sum = sum + arr[i];
		}

		if (sum == k) {
			count++;
		}

		// Sliding window
		for (int end = k; end < arr.length; end++) {

			sum = sum + arr[end];
			sum = sum - arr[end - k];

			if (sum == k) {
				count++;
			}
		}

		return count;
	}
}
