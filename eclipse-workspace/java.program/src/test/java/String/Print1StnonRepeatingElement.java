package String;
import java.util.*;
public class Print1StnonRepeatingElement {

	public static void main(String[] args) {
		
		String s="aacbqwertyanembccdde";
		Map<Character,Integer>has=new HashMap<>();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			has.put(ch,has.getOrDefault(ch,0)+1);
		}
		for(Map.Entry<Character,Integer>map:has.entrySet()) {
			if(map.getValue()==1) {
				System.out.println(map.getKey());
				break;
			}
		}

	}

}
