package String;

public class PalindromeString {

	public static void main(String[] args) {
		String s="mom";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
			
		}
		if(rev.equalsIgnoreCase(s)) {
			System.out.println("This is palindrome");
		}
		else {
			System.out.println("This is not palindrome");
		}

	}

}
