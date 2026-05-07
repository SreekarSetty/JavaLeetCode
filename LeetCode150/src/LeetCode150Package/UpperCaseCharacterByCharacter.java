package LeetCode150Package;

public class UpperCaseCharacterByCharacter 
{
	
	public static void main(String[]args) {
		String s = "Sreekar";
		String ans = "";
		for(int i=0;i<s.length();i++) {
			if(Character.isLowerCase(s.charAt(i))) {
				ans = ans + Character.toUpperCase(s.charAt(i));
			}
			else {
				ans = ans + s.charAt(i);
			}
		}
		System.out.println(ans);
		
		
		//METHOD 2
		
		String s1 = "Sreekar";
		char[] arr = s1.toCharArray();
		
		
		for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 'a' && arr[i] <= 'z') {
                arr[i] = (char) (arr[i] - 32);   // convert to uppercase
            }
        }

        String result = new String(arr);
        System.out.println(result);
	}

}
