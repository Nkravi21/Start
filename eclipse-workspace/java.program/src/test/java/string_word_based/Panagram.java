package string_word_based;

import java.util.HashSet;

public class Panagram {

	public static void main(String[] args) {
   //all the 26 letter available in the sentence;
		String s="The Quick Brown fox jumps over the lazy dog ";
		String s1=s.toLowerCase();
		HashSet<Character>set=new HashSet();
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			if(Character.isLetter(ch)) {
				set.add(ch);
			}
			
		}
		if(set.size()==26) {
			System.out.println("panagram");
		}
		else {
			System.out.println("not panagram");
		}

	}

}
