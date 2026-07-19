package String;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Duplicate_Character_in_String {

	public static void main(String[] args) {
		String s="fxzsxgfs";
		LinkedHashMap<Character,Integer>has=new LinkedHashMap();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(has.containsKey(ch)) {
				has.put(ch, (has.get(ch)+1));
			}
			else {
				has.put(ch,1);
			}
		}
			for(Entry<Character, Integer>map:has.entrySet()) {
				if(map.getValue()>1) {
					System.out.println(map.getKey()+""+map.getValue()+" ");
					
				}
			}
		}
		

	}


