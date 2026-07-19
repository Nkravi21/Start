package Set;
import java.util.*;
public class Remove_Duplicates_element_Using_HashSet__And_Arraylist {

	public static void main(String[] args) {
int[]a= {1,4,5,4,7,8,6,7,8,4,5,7};
System.out.println("After removing duplicate elements");
LinkedHashSet<Integer>set=new LinkedHashSet<>();
 for(int i=0;i<a.length;i++) {
	 set.add(a[i]);
 }
 ArrayList<Integer>list=new ArrayList<>(set);
 for(int j=0;j<list.size();j++) {
	 
	 System.out.print(list.get(j)+" ");
 }

	}

}
