import java.util.*;
public class NonrepeatingSubstring {

	public static void main(String[] args) {
		
		    
		         String s = "teststeste";
		         int maxlength = 0;
		        Set<String>biglist=new HashSet<>();
		        for(int i=0;i<s.length();i++){
		            for(int j=i+1;j<=s.length();j++){
		                String s1=s.substring(i,j);
		                Set<Character>set=new HashSet<>();
		                
		                for(int k=0;k<s1.length();k++){
		                    set.add(s1.charAt(k));
		                }
		               if(set.size()==s1.length()){
		                    if(s1.length()>=maxlength){
		                        maxlength=s1.length();
		                        biglist.clear();
		                        biglist.add(s1);
		                    }else if(s1.length()==maxlength){
		                       
		                        biglist.add(s1);
		                    }
		                }
		                
		            }
		        }
		        
		         System.out.println( "unique biggest substring " + biglist);
		        
		    }
		

	}


