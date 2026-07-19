
public class Comaprewithmaxelement {

	public static void main(String[] args) {
		int[]a= {1,2,4,7,8,9};
		int max=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
				
			}
		}
		for(int j=0;j<a.length;j++) {
		  if(a[j]!=max) {
			  System.out.println(a[j]+"<"+max);
		  }
		}
	}

}
/*// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public static void main(String[] args) {
        int[]a= {1,4,8,5,6,7,3};
        TreeMap<Integer,Integer>tmap=new TreeMap<>();
        for(int i=0;i<a.length;i++){
            tmap.put(a[i],tmap.getOrDefault(a[i],0)+1);
        }
       ArrayList<Integer>lst=new ArrayList<>(tmap.keySet());
            for(int j=0;j<lst.size()-1;j++){
                System.out.println(lst.get(j)+"<"+lst.get(j+1));
                if(j<lst.size()-2){
                    System.out.println(",");
                }
            }
        
        
        
    }
}*/