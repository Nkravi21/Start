package basic_String_Progrm;

public class AllPOssibleSubString {

	public static void main(String[] args) {
String s="aabbabac";
for(int i=0;i<s.length();i++) {
	for(int j=i+1;j<=s.length();j++) {
//		System.out.print(s.substring(i,j)+" ");
		//if print the string lengthmorethan equal to 2;
		String s1=s.substring(i,j);
	if(s1.length()>=2) {
			System.out.print(s1+" ");
		}
	}
}

	}

}
