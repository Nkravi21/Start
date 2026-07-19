package Set;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateElementsOfString {

	
	    public static void main(String[] args) {
	        String s = "I am Ravi I am";
	        String[] s1 = s.toLowerCase().split(" ");
	        
	        Set<String> set = new LinkedHashSet<>();
	        
	        for (int i = 0; i < s1.length; i++) {
	            set.add(s1[i]);
	        }

	        for (String word : set) {
	            System.out.print(word + " ");
	        }
	    }
	}
/*String s="I am Ravi I am";
 * String []s1=s.toLoerCase().split(" ");
 * Set<String>set=new LinkedHashSet<>();
 * for(int i=0;i<s1.length;i++){
 * set.add(s1[i]);
 * }
 * List<String>lst=new ArrayList<>(set);
 * for(int i=0;i<lst.size();i++){
 * System.out.print(lst.get(i));
 * 
 * }
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */
