package Array_Using_HashMap;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class Occurence_Of_Each_Character_UsingMap {

	public static void main(String[] args) {
		int[]a= {1,2,3,4,1,2,8,7};
		LinkedHashMap<Integer,Integer>has=new LinkedHashMap();
		for(int i=0;i<a.length;i++) {
			if(has.containsKey(a)) {
				has.put(a[i], has.get(a[i])+1);
			}
			else {
				has.put(a[i],1);
			}
		}
		System.out.println(has);
		

	}

}
/*import java.util.*;
class Main {
    public static void main(String[] args) {
       String[] s= {"banana", "strawberry", "apple", "banana"};
      LinkedHashMap<String,Integer>has=new LinkedHashMap<>();
      for(String x:s){
            has.put(x,has.getOrDefault(x,0)+1);
      }
      for(String key:has.keySet())
      {
          System.out.println(key+":"+has.get(key));
      }    

}
}*/
