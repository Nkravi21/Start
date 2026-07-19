package String;

import java.util.LinkedHashMap;

public class OccurenceOfString_UsingMap {

	public static void main(String[] args) {
		String s="hdssfdsaaasx";
		LinkedHashMap<Character, Integer> has=new LinkedHashMap();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(has.containsKey(ch)) {
				has.put(ch,has.get(ch)+1);
			}
			else {
				has.put(ch,1);
			}
			
		}
		System.out.println(has);
	}

}
