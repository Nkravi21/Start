
public class LuckyNumber {

	public static void main(String[] args) {
		String s = "12323110";
		while(s.length()>1) {
			int first=s.charAt(0)-'0';
			int second=s.charAt(1)-'0';
			int sum=first+second;
			s=sum+s.substring(2);
			System.out.println(s);
		}

	}

}
/*public class Main {
    public static void main(String[] args) {
        String s = "12323110";
        
        while (s.length() > 1) {
            // Convert first two characters to integers
            int first = Character.getNumericValue(s.charAt(0));
            int second = Character.getNumericValue(s.charAt(1));
            
            // Sum the digits
            int sum = first + second;
            
            // Build the new string: sum + rest of the string (from index 2)
            s = sum + s.substring(2);
            
            // Print each intermediate result
            System.out.println(s);
        }
    }
}

*/

/*import java.util.*;
class Main {
    public static void main(String[] args) {
       String s="123456";
       LinkedList<Integer>lst=new LinkedList<>();
     char[] ch=s.toCharArray();
     for(char c:ch){
         lst.add(Character.getNumericValue(c));
     }
      
       while(lst.size()>1){
          int first=lst.getFirst();
          lst.remove();
          int second=lst.getFirst();
          lst.remove();
          int sum=first+second;
          if(sum>=10)
          {
              lst.addFirst(sum%10);
              lst.addFirst(sum/10);
          }
          else
          {
               lst.addFirst(sum);
          }
         
          for(int d:lst)
        System.out.print(d+" ");
        System.out.println("");
       
       }
       
       
    }
}*/