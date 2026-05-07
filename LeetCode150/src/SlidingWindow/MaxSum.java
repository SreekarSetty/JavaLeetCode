package SlidingWindow;

public class MaxSum {
	

	

	public static void main(String[]args) {
		int[] arr = {2,1,5,1,3,2};
		
		int k=3;
		
		System.out.println(MaxSum(arr,k));
	}

	private static int MaxSum(int[] arr, int k) {
		
		int sum =0;
		int maxSum =0;
		
		//First Window
		for(int i=0;i<k;i++) {
			sum = sum + arr[i];
		}
		//Max Sum will be equal to Sum as there this is intial
		maxSum = sum;
		
		for(int j=k;j<arr.length;j++)
		{
			sum = sum + arr[j];
			sum = sum - arr[j-k];
			maxSum = Math.max(maxSum, sum);
		}
		return maxSum; 
	}

}
