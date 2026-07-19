package Set;

import java.util.LinkedHashSet;

public class Remove_Duplicates_words_Using_HashSet {

	public static void main(String[] args) {
String s="My name Is Name SUmanth Is Sumanth";
String[]s1=s.split(" ");
LinkedHashSet<String> set=new LinkedHashSet<>();

for(int i=0;i<s1.length;i++) {
	set.add(s1[i].toLowerCase());
	
}

for(String word:set) {
	System.out.print(word+" ");
	}
	}
}
