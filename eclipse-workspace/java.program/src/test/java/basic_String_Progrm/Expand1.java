package basic_String_Progrm;

public class Expand1 {

	public static void main(String[] args) {
		
		String s="a2b2c1d2fg";
		
		int i=0;
		while(i<s.length()) {
			char ch=s.charAt(i);
			if(i+1<s.length()&&Character.isDigit(s.charAt(i+1))) {
				int count=s.charAt(i+1)-48;
				for(int j=0;j<count;j++) {
					System.out.print(ch);
				}
				i+=2;
			}
			else {
				System.out.print(ch);
				i++;
			}
		}

	}

}
