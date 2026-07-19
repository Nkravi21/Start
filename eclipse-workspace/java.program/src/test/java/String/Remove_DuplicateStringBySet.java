
package String;

import java.util.*;

public class Remove_DuplicateStringBySet {

	public static void main(String[] args) {
		String s = "My name is India name is ";
		String[] s1 = s.toLowerCase().split(" ");
		List<String> lst = new ArrayList<>();
		for (int i = 0; i < s1.length; i++) {
			lst.add(s1[i]);
		}
		Set<String> set = new LinkedHashSet<>();
		for (int i = 0; i < lst.size(); i++) {
			set.add(lst.get(i));
		}
		for (String words : set) {
			System.out.print(words+" ");
		}
		
		

	}

}
