
public class CheckNoofpalindrome {
	public static void main(String[] args) {
		
		String[] s = {"mom", "dad", "mom", "padgd", "ravi", "paaap", "paap"};
		
		int count=0;
		System.out.println("palindromes are:");
		for(int i=0;i<s.length;i++) {
			String s1=s[i];
			String rev="";
			for(int j=0;j<s1.length();j++) {
				rev=s1.charAt(j)+rev;
			}
			if(rev.equalsIgnoreCase(s1)) {
				System.out.println(s1);
				count++;
			}
		}
		
		System.out.println("The number of palindrome is:"+count);
		
	}

}
/*
import java.util.*;
class Main {
    public static void main(String[] args) {
        String[]s= {"mom","dad","mom","ravi","paaap","paap"};
        System.out.println("The palindromes are:");
       List<String>lst=new ArrayList<>();
        for(int i=0;i<s.length;i++){
            String s1=s[i];
            String rev="";
            for(int j=0;j<s1.length();j++){
                rev=s1.charAt(j)+rev;
            }
            if(rev.equalsIgnoreCase(s1)){
                
                lst.add(s1);
               
            }
        }
       System.out.println("The number of palindrome is:"+lst.size());
       for(String str:lst){
           System.out.print(str+" ");
       }
    }
}*/