package Set;
import java.util.*;
public class Print_words_AscendingOrder_withT_Count_using_ArrayList {

	public static void main(String[] args) {
String []s= {"apple","hsdfsf","gssa","bsgaga"};
TreeSet<String>set=new TreeSet<>();
for(int i=0;i<s.length;i++) {
	set.add(s[i].toLowerCase());
}
ArrayList<String>list=new ArrayList<String>(set);
for(int j=0;j<list.size();j++) {
	System.out.print(list.get(j)+" ");
}

	}

}
