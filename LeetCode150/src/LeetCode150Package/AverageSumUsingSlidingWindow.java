package LeetCode150Package;

public class AverageSumUsingSlidingWindow {
	
	
	public static void main(String[]args) {
		int arr[] = {1, 12, -5, -6, 50, 3};
		int k = 4;
		
		System.out.println(MaxAvgSum(arr,k));
	}
	
	private static double MaxAvgSum(int[]arr,int k) {
		
		double sum =0;
		double maxSum = Double.MIN_VALUE;
		
		
		//Calculate the first k sum
		for(int i=0;i<k;i++) {
			sum = sum+arr[i];
		}
		
		maxSum = sum;
		
		
		//Sliding Window Starts
		for(int end = k;end<arr.length;end++) {
			sum = sum+arr[end];
			sum = sum - arr[end-k];
			maxSum = Math.max(maxSum, sum);
		}
		return maxSum/k;
	}

}
