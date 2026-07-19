package String;

public class VowelsInUpperCase {

	public static void main(String[] args) {
		  String s = "my name is ravi";
		  String result="";
		  for(int i=0;i<s.length();i++) {
			  char ch=s.charAt(i);
			  if("aeiou".indexOf(ch)!=-1) {
				  result+=Character.toUpperCase(ch);
			  }else {
				  result+=ch;
			  }
		  }
		  System.out.println(result);

	}

}
