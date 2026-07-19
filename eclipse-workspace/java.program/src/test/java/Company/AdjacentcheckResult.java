package Company;

public class AdjacentcheckResult {

	public static void main(String[] args) {
	String s="658488";
	String result="";
	for(int i=0;i<s.length()-1;i++) {
		char a=s.charAt(i);
		char b=s.charAt(i+1);
		if(a>b) {
			result+=">";
		}else if(a<b) {
			result+="<";
		}else {
			result+="=";
		}
	}
System.out.println(result);
	}

}
