import java.util.*;
public class SquareTheElementThenSort {

	public static void main(String[] args) {
		int[]a= {-4,-1,0,3,10};
		for(int i=0;i<a.length;i++){
			a[i]=a[i]*a[i];
		}
		TreeMap<Integer,Integer>has=new TreeMap<>();
		for(int i=0;i<a.length;i++) {
				has.put(a[i],has.getOrDefault(a[i],0)+1);
		}
      for(Map.Entry<Integer, Integer>map:has.entrySet()) {
    	  System.out.print(map.getKey()+" ");
      }
	}

}
