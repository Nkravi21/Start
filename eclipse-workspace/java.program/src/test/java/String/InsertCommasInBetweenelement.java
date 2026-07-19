package String;
import java.util.*;
public class InsertCommasInBetweenelement {

	public static void main(String[] args) {
		  String s="maven  is  maven build is tool";
	       String[]s1=s.split("\\s+");
	       
	       LinkedHashMap<String,Integer>has=new LinkedHashMap<>();
	       String result="";
	       boolean first=true;
	       for(int i=0;i<s1.length;i++){
	           has.put(s1[i],has.getOrDefault(s1[i],0)+1);
	           if(has.get(s1[i])>1){
	               if(!first){
	                   result+=",";
	               }
	               result+=i;
	               first=false;
	           }
	          
	           
	           
	       }
	       System.out.print(result);
	       

	}

}
