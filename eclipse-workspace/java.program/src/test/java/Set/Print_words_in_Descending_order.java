package Set;
import java.util.*;
public class Print_words_in_Descending_order {

	public static void main(String[] args) {
		String []s= {"apple","dghad","hgasa","yeqyda"};
		TreeMap<String,Integer>map=new TreeMap<>();
		for(int i=0;i<s.length;i++) {
			String s1=s[i].toLowerCase();
			map.put(s1, 1);
		}
    ArrayList<String>list=new ArrayList<>(map.descendingKeySet());
    for(int j=0;j<list.size();j++) {
    	System.out.print(list.get(j)+" ");
    }
	}

}
