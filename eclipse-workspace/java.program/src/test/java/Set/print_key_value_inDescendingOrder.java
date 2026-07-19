package Set;
import java.util.*;

public class print_key_value_inDescendingOrder {

	public static void main(String[] args) {
		String[]s= {"gha","ewt","uid","fdg"};
		TreeMap<String,Integer>map=new TreeMap<>();
		for(int i=0;i<s.length;i++) {
			String s1=s[i].toLowerCase();
		if(map.containsKey(s1)) {
			map.put(s1,map.get(s1)+1);
		}
		else {
			map.put(s1, 1);
		}
		
		}
		
		ArrayList<String>list=new ArrayList<>(map.descendingKeySet());
		for(int j=0;j<list.size();j++) {
			System.out.print(list.get(j)+" ");
		}

	}

}
