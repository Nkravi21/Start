package Collection;
import java.util.*;
public class DuplicateIndex {

	public static void main(String[] args) {
int[]a= {12,4,5,18,4,12,15};
Map<Integer,Integer>has=new HashMap<>();
for(int i=0;i<a.length;i++) {
	has.put(a[i],has.getOrDefault(a[i],0)+1);
	if(has.get(a[i])>1) {
		System.out.print(i+" ");
	}
}

	}

}
