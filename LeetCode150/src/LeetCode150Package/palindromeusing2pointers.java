package LeetCode150Package;

public class palindromeusing2pointers {
	public static boolean isPalindrome(String s) {
		int left = 0;
		int right = s.length() - 1;

		while (left < right) {
			if (s.charAt(left) != s.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}

	public static void main(String[] args) {
		String str1 = "madam";
		String str2 = "hello";

		System.out.println(str1 + " -> " + isPalindrome(str1)); // true
		System.out.println(str2 + " -> " + isPalindrome(str2)); // false
	}
}
