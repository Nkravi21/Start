package String;
import java.util.*;

public class MissingDigit_BySet {

	public static void main(String[] args) {
		String s="12458";
		int n=8;
		Set<Integer>set=new HashSet<>();
		for(char ch:s.toCharArray()) {
			set.add(ch-'0');
		}
		for(int i=1;i<=n;i++) {
			if(!set.contains(i)) {
				System.out.println(i+" ");
			}
		}
		
	}

}
