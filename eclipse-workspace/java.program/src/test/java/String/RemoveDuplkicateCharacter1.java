package String;
import java.util.*;
public class RemoveDuplkicateCharacter1 {

	public static void main(String[] args) {
		String s="I am Ravi Bhushan kumar";
		String result="";
		Set<Character>set=new LinkedHashSet<>();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if( ch==' ') {
				result+=ch;
			}else if(!set.contains(ch)) {
			set.add(ch);
			result+=ch;
		}
	
		
		
	}
		System.out.println(result);

}
}
