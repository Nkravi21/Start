
public class CheckHIghestPalindrome {

	public static void main(String[] args) {
		String[]s= {"mom","dad","mom","ravi","paaap","paap"};
		String lpalindrome="";
		int count=0;
		for(int i=0;i<s.length;i++) {
		String s1=s[i];
		String rev="";
		for(int j=0;j<s1.length();j++) {
			rev=s1.charAt(j)+rev;
		}
		if(rev.equalsIgnoreCase(s1)) {
			if(s1.length()>lpalindrome.length()) {
				lpalindrome=s1;
			}
			
		}
		
		}
		for(int i=0;i<s.length;i++) {
			if(s[i].equalsIgnoreCase(lpalindrome)) {
				count++;
			}
		}
		System.out.println(lpalindrome);
		System.out.println(count);
		

	}

}
