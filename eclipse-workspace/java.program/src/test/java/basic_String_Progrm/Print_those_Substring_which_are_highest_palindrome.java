package basic_String_Progrm;

public class Print_those_Substring_which_are_highest_palindrome {

	public static void main(String[] args) {
		String s="aabbabac";
		int length=0;
		String s3="";
		for(int i=0;i<s.length();i++){
			for(int j=i+1;j<=s.length();j++) {
				String s1=s.substring(i,j);
				String s2=new StringBuilder(s1).reverse().toString();
				if(s1.equals(s2) && length<s1.length()) {
					length=s1.length();
					s3=s1;
				}
				
				
			}
			
}
		   System.out.println(s3 );

	}

}
/*

for(int i=0;i<s.length();i++){
    for(int j=i+1;j<=s.length();j++){
        String s1=s.substring(i,j);
        String rev="";
        for(int k=0;k<s1.length();k++){
            rev=s1.charAt(k)+rev;
        }
        if(s1.equalsIgnoreCase(rev)&&s1.length()>1){
            System.out.print(s1+" ");
        }
      
    }
}

}
*/
