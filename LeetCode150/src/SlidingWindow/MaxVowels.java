package SlidingWindow;

public class MaxVowels {

	public static void main(String[] args) {
		String str = "Sreekar";
		int k = 4;
		int count = maxVowelsCount(str, k);
		
		System.out.println(count);
	}

	private static int maxVowelsCount(String str, int k) {
		// TODO Auto-generated method stub

		int count = 0;
		int maxCount =0;
		char[] strarr = str.toLowerCase().toCharArray();

		//first window
		for (int i = 0; i < k; i++) {
			if (strarr[i] == 'a' || strarr[i] == 'e' || strarr[i] == 'i' || 
					strarr[i] == 'o' || strarr[i] == 'u') {
				
				count++;

			}
		}
		
		maxCount = count;
		//Sliding window starts from here
		for(int j=k;j<strarr.length;j++) {
			if(strarr[j] == 'a' || strarr[j] == 'e' || strarr[j] == 'i' || 
					strarr[j] == 'o' || strarr[j] == 'u') {
				count ++;
			}
			
			if(strarr[j-k] == 'a' || strarr[j-k] == 'e' || strarr[j-k] == 'i' || 
					strarr[j-k] == 'o' || strarr[j-k] == 'u')  {
				count --;
			}
			
			maxCount = Math.max(maxCount, count);
		}

		return maxCount;
	}

}
