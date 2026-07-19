package Collection;

import java.util.*;

public class ReverseUsingList {

	public static void main(String[] args) {
		List<Integer>l1=List.of(1,2,3,4,5);
		LinkedList<Integer>list=new LinkedList<>();
		for(int i=l1.size()-1;i>=0;i--) {
			list.add(l1.get(i));
		}
		System.out.println(list);

	}

}
/*
import java.util.List;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        List<Integer> l1 = List.of(1, 2, 3, 4, 5); // Immutable list

        // Convert to LinkedList
        LinkedList<Integer> linkedList = new LinkedList<>(l1);

        // Reverse using descendingIterator
        System.out.println("Reversed List:");
        for (Integer num : linkedList.descendingIterator()) {
            System.out.print(num + " ");
        }
    }
}
*/