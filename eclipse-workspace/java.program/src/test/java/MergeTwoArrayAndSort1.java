import java.util.*;
public class MergeTwoArrayAndSort1 {

	public static void main(String[] args) {
		int[]a= {1,6,3,0,0,0};
		int[]b= {4,5};
		List<Integer>lst=new ArrayList<>();
		for(int x:a) {
			if(x!=0) {
				lst.add(x);
			}
		}
		for(int x:b) {
			lst.add(x);
		}
		for(int i=0;i<lst.size();i++) {
			System.out.print(lst.get(i)+" ");
		}

	}

}

