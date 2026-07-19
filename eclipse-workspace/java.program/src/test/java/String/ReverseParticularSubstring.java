package String;

public class ReverseParticularSubstring {

	public static void main(String[] args) {
		String s="ravibhushankumar";
		String s1=s.substring(0,4);
		String reverse="";
		for(int i=s1.length()-1;i>=0;i--) {
			reverse=reverse+s1.charAt(i);
			
			
		}
	String remaining=s.substring(4);
	String result=reverse+remaining;
	System.out.println(result);

	}

}
/*String s="ravibhushankumar";
  String rev="";
  for(int i=0;i<s.length()-1;i++){
  if(i<=6){
  rev=s.charAt(i)+rev;
  }
  else{
  rev=rev+s.charAt(i)
  }
  }
  System.out.print(rev);
  
  
 
 *
 */
