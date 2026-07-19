package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AssesmentRound {

	public static void main(String[] args) {
		List<Integer>l1=List.of(3, 8, 30, 2, 3, 5, 13, 8, 19, 21);
		List<Integer>l2=List.of(8, 74, 5, 2, 49, 13, 81);
		List<Integer>l3=new ArrayList<Integer>(l1);
		l3.addAll(l2);
		Set<Integer>s1=new HashSet<>(l3);
		System.out.println(s1);
		
		
		

	}

}
