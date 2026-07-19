
public class InterviewString {

	public static void main(String[] args) {
		String s="123 456";
		String[] s1=s.split(" ");
	  
	  for(int i=0;i<s1.length;i++) {
		 String s2=s1[i];
		 String rev="";
		 for(int j=0;j<s2.length();j++) {
			 rev=s2.charAt(j)+rev;
		 }
		 int len=s2.length();
		 int middle=Character.getNumericValue(s2.charAt(5));
		 int last=Character.getNumericValue(s2.charAt(2));
		 int product=middle*last;
		 System.out.print(rev+product+" ");
	  }
	 

	}

}
