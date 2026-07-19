package basic_String_Progrm;

public class ExpandString {

	public static void main(String[] args) {
		String s="a2b2c1d2";
		for(int i=0;i<s.length();i=i+2) {
			int count=s.charAt(i+1)-48;
			char ch=s.charAt(i);
			for(int j=0;j<count;j++) {
				System.out.print(ch);
			}
		}

	}

}
