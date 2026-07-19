package basic_String_Progrm;
import java.util.*;
public class Panagram {

	public static void main(String[] args) {
		String s = "The quick brown fox jumps over the lazy dog";
		String s1=s.toLowerCase();
		Set<Character>set=new HashSet<>();
		for(char ch:s.toCharArray()) {
			if(ch>='a'&&ch<='z') {
				set.add(ch);
			}
		}
		if(set.size()==26) {
			System.out.println("panagram");
		}else {
			System.out.println("not panagram");
		}

	}

}
