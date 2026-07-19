package Array_Using_HashMap;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class DuplicateElement_in_Array {

	public static void main(String[] args) {
		int[]a= {1,5,4,5,4,52,1};
		LinkedHashMap<Integer, Integer>has=new LinkedHashMap<>();
		for(int i=0;i<a.length;i++) {
			if(has.containsKey(a[i])) {
				has.put(a[i],has.get(a[i])+1);
			}
			else 
				has.put(a[i],1);
			
		}
		//System.out.println(has);
		for(Entry<Integer,Integer> map: has.entrySet()) {
			if(map.getValue()>1){
				System.out.println(map.getKey());
			}
		}

	}

}
