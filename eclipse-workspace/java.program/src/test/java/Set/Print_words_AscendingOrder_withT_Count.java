package Set;
import java.util.*;
public class Print_words_AscendingOrder_withT_Count {

	public static void main(String[] args) {
String []s= {"apple","tomatO","Digger","rEsagx","BdaxF","apple"};
TreeSet<String>set=new TreeSet<>();
for(int i=0;i<s.length;i++) {
	set.add(s[i].toLowerCase());
}
for(String word:set) {
	System.out.print(word+" ");
}

	}

}
