package String;

public class Reverse_Sentence {

	public static void main(String[] args) {
		String s="My name is Ravi";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			 rev=rev+s.charAt(i);
		}
		System.out.println(rev);

	}

}
//public static void main(String[] args) {
//    String s="My name is Rana";
//    String []s1=s.split(" ");
//    String rev="";
//    for(int i=s1.length-1;i>=0;i--){
//        for(int j=0;j<s1[i].length();j++){
//            System.out.print(rev+s1[i].charAt(j));
//        }
//      System.out.print(" ");  
//    }
//    
//    