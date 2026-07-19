package Set;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class Remove_Duplicates_words_Using_HashSet__And_Arraylist {

	public static void main(String[] args) {
     
		String s="My name is Ravi Name Is My";
		String[]s1=s.split(" ");
		LinkedHashSet<String>set=new LinkedHashSet<>();
		for(int i=0;i<s1.length;i++) {
			set.add(s1[i].toLowerCase());
		}
		ArrayList<String>list=new ArrayList<>(set);
		for(int j=0;j<list.size();j++) {
			System.out.print(list.get(j)+" ");
		}
		
		
	}

}
