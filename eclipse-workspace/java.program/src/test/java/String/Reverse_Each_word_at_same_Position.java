package String;

public class Reverse_Each_word_at_same_Position {

	public static void main(String[] args) {
		String s="My name is Bhole";
		String[] s1=s.split(" ");
		String rev="";
		for(int i=0;i<s1.length;i++) {
			for(int j=s1[i].length()-1;j>=0;j--) {
				rev=rev+s1[i].charAt(j);
				
			}
			rev=rev+" ";
		}
		System.out.print(rev.trim());

	}

}
