package Array_Using_HashMap;
import java.util.*;
public class DuplicateAsending {

	public static void main(String[] args) {
		
		int[]a= {9,9,9,3,1,4,7,9,4,5,5,7,0,0,0};
		TreeMap<Integer,Integer>has=new TreeMap<>();
		for(int i=0;i<a.length;i++) {
			has.put(a[i],has.getOrDefault(a[i],0)+1);
		}
		for(Map.Entry<Integer, Integer>map:has.entrySet()) {
			if(map.getValue()>1) {
				System.out.print(map.getKey()+" ");
			}
		}
		

	}

}
