package String;

import java.util.LinkedHashMap;

public class OccurenceOfCharactersinAsenetence {

	public static void main(String[] args) {
		String s = "My name is my name is Sumanth";
		String[] words = s.split(" ");
		LinkedHashMap<String,Integer>wordcount=new LinkedHashMap();
		for(int i=0;i<words.length;i++) {
			String word=words[i].toLowerCase();
			if(wordcount.containsKey(word)) {
				wordcount.put(word, wordcount.get(word)+1);
			}
			else {
				wordcount.put(word, 1);
			}
		}
		System.out.println(wordcount);
	}

}
