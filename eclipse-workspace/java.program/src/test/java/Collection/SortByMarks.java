package Collection;
import java.util.*;
public class SortByMarks {

	public static void main(String[] args) {
		Map<String,Integer>has=new HashMap<>();
		has.put("Maths", 87);
		has.put("phy", 92);
		has.put("che", 56);
		has.put("eng", 72);
		
		
		//A List is created from this set because sets can't be sorted, but lists can.
		
		List<Map.Entry<String, Integer>>list=new ArrayList<>(has.entrySet());
		
		//has.entrySet() returns a set of key-value pairs (Map.Entry objects).
		
		
		//This line sorts the list in ascending order of the values (marks).
		
		//Map.Entry.comparingByValue() is a built-in comparator that compares entries based on their values (Integer in this case).
		
           list.sort(Map.Entry.comparingByValue());
		
		//The sorted list is iterated, and each key-value pair (subject and mark) is printed.
           
		for(Map.Entry<String, Integer>entry:list) {
			System.out.println(entry.getKey()+" "+entry.getValue());
		}

	}

}
