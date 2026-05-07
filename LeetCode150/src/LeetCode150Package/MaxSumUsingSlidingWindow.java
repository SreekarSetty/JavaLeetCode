package LeetCode150Package;

public class MaxSumUsingSlidingWindow {
	

	public static void main(String[]args) {
		int[] arr = {2,1,5,1,3,2};
		
		int k=3;
		
		System.out.println(MaxSum(arr,k));
	}

	private static int MaxSum(int[] arr, int k) {
		
		int sum = 0;
		int maxsum = Integer.MIN_VALUE;
		
		//calculate the window sum
		for(int i=0;i<k;i++) {
			sum = sum + arr[i];
		}
//		System.out.println(sum);
		
		maxsum = sum;
		
		//sliding window starts
		for(int j=k;j<arr.length;j++) {
			sum = sum +arr[j];
			sum = sum - arr[j-k];
			maxsum = Math.max(maxsum, sum);
		}
		return maxsum;
	}
}


