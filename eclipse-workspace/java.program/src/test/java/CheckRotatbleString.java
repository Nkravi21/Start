
public class CheckRotatbleString {

	public static void main(String[] args) {
		String s1="abcd";
		String s2="dabc";
		if(s1.length()!=s2.length()) {
			System.out.println("s2 is not rotatable differ by length");
		}else {
			String temp=s1+s1;
			if(temp.contains(s2)) {
				System.out.println("s2 is rotatable");
			}else {
				System.out.println("s2 is not rotatable");
			}
		}

	}

}
