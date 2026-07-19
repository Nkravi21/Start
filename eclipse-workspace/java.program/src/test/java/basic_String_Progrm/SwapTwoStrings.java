package basic_String_Progrm;

public class SwapTwoStrings {

	public static void main(String[] args) {
		String s1="apple";
		String s2="mango";
		System.out.println("Before swapping");
		System.out.println("s1:"+s1);
		System.out.println("s2:"+s2);
		
		s1=s1+s2;
		//s2=s1.substring(0,5);
		s2=s1.substring(0,s1.length()-s2.length());
		s1=s1.substring(s1.length()-s2.length());//s1=s1.Substring(5)
		System.out.println("After swapping");
		System.out.println(" s1: "+s1);
		System.out.println(" s2: "+s2);
	}

}
