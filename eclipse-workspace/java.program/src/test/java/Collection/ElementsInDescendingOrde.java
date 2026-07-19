package Collection;
import java.util.*;
public class ElementsInDescendingOrde {

	public static void main(String[] args) {
		TreeSet<Integer>s=new TreeSet<>(Comparator.reverseOrder());
		s.add(12);s.add(18);s.add(25);s.add(10);s.add(54);
		System.out.println(s);
		

	}

}
