import java.util.*;
public class Package {

	public static void main(String[] args) {
	
		
		int[]a={2,2,4,8,8};
    List<Integer> lst=new ArrayList<>();
       for(int x:a) {
    	   lst.add(x);
       }
       for(int i=0;i<lst.size()-1;i++) {
    	   if(lst.get(i).equals(lst.get(i+1))) {
        	   int sum=lst.get(i)+lst.get(i+1);
        	   lst.set(i, sum);
        	   lst.remove(i+1);
        	   i--;
           }
       }
       System.out.println(lst);
     
	}

}
