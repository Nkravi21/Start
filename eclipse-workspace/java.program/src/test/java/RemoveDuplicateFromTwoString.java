import java.util.*;
public class RemoveDuplicateFromTwoString {

	public static void main(String[] args) {
		  String a1[] = {"emma", "illa", "ravi", "aa", "ee"};
	        String a2[] = {"aa", "bb", "cc", "dd", "ee"};
	        List<String>lst=new ArrayList<>();
	        for(String s:a1){
	            lst.add(s);
	        }
	        for(String s:a2){
	            lst.add(s);
	        }
	       LinkedHashMap<String,Integer>has=new LinkedHashMap<>();
	       for(int i=0;i<lst.size();i++){
	           has.put(lst.get(i),has.getOrDefault(lst.get(i),0)+1);
	       }
	       for(Map.Entry<String,Integer>map:has.entrySet()){
	           if(map.getValue()==1){
	               System.out.print(map.getKey()+" ");
	           }
	       }

	}

}

/*String a1[]={"emma","illa","ravi","aa","ee"};
           String a2[]={"aa","bb","cc","dd","ee"} ;
           String[]c=new String[a1.length+a2.length];
           int index=0;
           for(int i=0;i<a1.length;i++){
               if(i<a1.length){
                   c[index++]=a1[i];
               }
           }
           for(int j=0;j<a2.length;j++){
               if(j<a2.length){
                   c[index++]=a2[j];
               }
           }
          LinkedHashMap<String,Integer>has=new LinkedHashMap<>();
          for(int i=0;i<c.length;i++){
              has.put(c[i],has.getOrDefault(c[i],0)+1);
          }
          for(Map.Entry<String,Integer>map:has.entrySet()){
              if(map.getValue()==1){
                  System.out.print(map.getKey()+" ");
              }
          }
 * */
/*import java.util.*;
class Main {
    public static void main(String[] args) {
        String a1[] = {"emma", "illa", "ravi", "aa", "ee"};
	        String a2[] = {"aa", "bb", "cc", "dd", "ee"};
	        List<String>lst=new ArrayList<>();
	        for(String x:a1){
	            lst.add(x);
	        }
	        for(String x:a2){
	            lst.add(x);
	        }
	        for(int i=0;i<lst.size();i++){
	            for(int j=i+1;j<lst.size();j++){
	                if(lst.get(i).equals(lst.get(j))){
	                    
	                    lst.remove(j);
	                    lst.remove(i);
	                    i--;
	                    break;
	                
	            }
	        }
	        }
	        System.out.print(lst);
    }
}*/
