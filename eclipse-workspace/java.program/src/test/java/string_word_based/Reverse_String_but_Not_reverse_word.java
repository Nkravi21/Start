package string_word_based;

public class Reverse_String_but_Not_reverse_word {

	public static void main(String[] args) {
	String s="I am A good Boy";
	String[]s1=s.split(" ");
	for(int i=s1.length-1;i>=0;i--) {
		System.out.print(s1[i]+" ");
	}
	}

}
