import java.util.*;
public class MergeTwoArraysAndSort {

	public static void main(String[] args) {
		int[]a={1,3,5,0,0};
	       int[]b={4,6};
	       int[]c=new int[a.length];
	       int index=0;
	       for(int i=0;i<a.length;i++) {
	    	   if(a[i]!=0) {
	    		   c[index++]=a[i];
	    	   }
	       }
	       for(int i=0;i<b.length;i++) {
	    	   if(b[i]!=0) {
	    		  c[index++]=b[i];
	    	   }
	       }
	       TreeMap<Integer,Integer>has=new TreeMap<>();
	       for(int i=0;i<c.length;i++) {
	    	   has.put(c[i],has.getOrDefault(c[i],0)+1);
	       }
	       for(Map.Entry<Integer, Integer>map:has.entrySet()) {
	    	   System.out.print(map.getKey()+" ");
	       }

	}

}
