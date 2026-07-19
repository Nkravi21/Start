package Array_Using_HashMap;

import java.util.Map;
import java.util.TreeMap;

public class SortingUsingMap {

	//Tree map give the output in natural order
	
	public static void main(String[] args) {
	 int[]a= {1,2,3,4,7,8,9,4,5,6};
	 TreeMap<Integer,Integer>has=new TreeMap<>();
	 for(int i=0;i<a.length;i++) {
		 if(has.containsKey(a[i])) {
			 has.put(a[i],has.get(a[i])+1);
		 }
		 else {
			 has.put(a[i],1);
		 }
	 }
	 for(Map.Entry<Integer, Integer>map:has.entrySet()) {
		 for(int i=0;i<map.getValue();i++) {
			 System.out.print(map.getKey()+" ");
		 }
	 }

	}

}
