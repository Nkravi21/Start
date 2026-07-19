package Array_Using_HashMap;
import java.util.*;
public class PrintMissingnumber {

	public static void main(String[] args) {
		int[]a= {1,6,8};
		Set<Integer>set=new HashSet<>();
		for(int i=0;i<a.length;i++) {
			set.add(a[i]);
		}
		for(int i=1;i<=10;i++) {
			if(!set.contains(i)) {
				System.out.println(i+" ");
			}
		}
		

	}

}
