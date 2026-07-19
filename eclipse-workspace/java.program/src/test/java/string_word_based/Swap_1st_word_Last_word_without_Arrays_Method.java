package string_word_based;

import java.util.Arrays;

public class Swap_1st_word_Last_word_without_Arrays_Method {

	public static void main(String[] args) {
		String s="I am a Good boy";
		String[] s1=s.split(" ");
		String temp=s1[s1.length-1];
		s1[s1.length-1]=s1[0];
		s1[0]=temp;
		System.out.println(Arrays.toString(s1));

	}

}
