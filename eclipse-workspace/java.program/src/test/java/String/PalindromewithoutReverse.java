package String;

public class PalindromewithoutReverse {

	public static void main(String[] args) {
		String s="Mom";
		boolean result=isPalindrome(s);
		System.out.println("isplaindrome:"+result);
		
	}
	
		public static boolean isPalindrome(String s) {
		String s1=s.toUpperCase();
		int start=0;
		int end=s.length()-1;
		while(start<end) {
			if(s1.charAt(start)!=s1.charAt(end)) {
				return false;
			}
				start++;
				end--;
			}
		
		return true;

	}

}
