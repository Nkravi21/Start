package basic_String_Progrm;

public class Print_those_Substring_which_are_palindrome {

	public static void main(String[] args) {
String s="aabbabac";
for(int i=0;i<s.length();i++) {
	for(int j=i+1;j<=s.length();j++) {
		String s1=s.substring(i,j);
		//wed use her estringbuilder beause it has reverse method and then convert into string
		String s2=new StringBuilder(s1).reverse().toString();
		if(s1.equals(s2)) {
			System.out.print(s1+" ");
		}
	}
}
	}

}
