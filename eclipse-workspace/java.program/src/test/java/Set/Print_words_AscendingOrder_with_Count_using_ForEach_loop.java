package Set;

import java.util.Map;
import java.util.TreeMap;

public class Print_words_AscendingOrder_with_Count_using_ForEach_loop {

	public static void main(String[] args) {
String []s= {"apple","dfas","acgffg","fred","yxdasd","dfas","acgffg"};
TreeMap<String,Integer>has=new TreeMap<>();
for(int i=0;i<s.length;i++) {
	String word=s[i].toLowerCase();
	has.put(word, has.getOrDefault(word, 0)+1);
	
	}
System.out.println(has);
for(Map.Entry<String, Integer>map:has.entrySet()) {
	if(map.getValue()==1) {
		System.out.print(map.getKey()+" ");
	}
}
	}

}
