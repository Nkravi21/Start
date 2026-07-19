package string_word_based;

import java.util.Arrays;

public class Swap_1st_word_Last_word {

	public static void main(String[] args) {
		String s="I am a Good boy";
		String[] s1=s.split(" ");
		String temp=s1[s1.length-1];
		s1[s1.length-1]=s1[0];
		s1[0]=temp;
	//	System.out.println(Arrays.toString(s1));

	String result="";
	for(int i=0;i<s1.length;i++) {
		
		result=result+s1[i];
		if(i!=s1.length-1) {
		result=	result+" ";
		}
	}
	System.out.println(result);

}
}

//o-p==boy am a Good I