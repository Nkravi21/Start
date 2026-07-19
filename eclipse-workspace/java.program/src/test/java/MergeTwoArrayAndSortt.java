import java.util.*;
public class MergeTwoArrayAndSortt {

	public static void main(String[] args) {
		int[]a={1,2,3,0,0};
        int[]b={4,7,6};
	List<Integer>lst=new ArrayList<>();
	for(int x:a) {
		if(x!=0) {
		lst.add(x);	
		}
	}
	for(int x:b) {
		if(x!=0){
			lst.add(x);
			
		}
	}
	for(int i=0;i<lst.size();i++) {
		for(int j=i+1;j<lst.size();j++) {
			if(lst.get(i)>lst.get(j)) {
				int temp=lst.get(i);
				lst.set(i, lst.get(j));//list.set(index, newValue);Replace the element at position index with newValue.
				lst.set(j, temp);
			}
		}
	}
	for(int x:lst) {
		System.out.println(x+" ");
		
	}

	}

}
