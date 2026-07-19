
public class NotReverseParticularWord {

	public static void main(String[] args) {
		
		
	       String s=" My name is Sumat";
	       
	       String[] s1=s.split(" ");
	       for(int i=s1.length-1;i>=0;i--)
	       {
	         // if(!s1[i].equals("My"))
	    	   if(i!=0)
	    	   
	           {
	               for(int j=s1[i].length()-1;j>=0;j--)
	               {
	                    System.out.print(s1[i].charAt(j));
	                }
	           System.out.print(" ");
	           
	           }
	           else
	           {
	               System.out.print(s1[i]+" ");
	           }
	       }
	           

	}

}
/*
 * when we want to reverse particular word
 
class Main {
    public static void main(String[] args) {
       String s="I live in noida in noida";
       String[]s1=s.split(" ");
       for(int i=0;i<s1.length;i++){
           if(s1[i].equals("in")){
               for(int j=s1[i].length()-1;j>=0;j--){
                   System.out.print(s1[i].charAt(j));
               }
           }
           else{
               for(int j=0;j<s1[i].length();j++){
                   System.out.print(s1[i].charAt(j));
               }
           }
           System.out.print(" ");
       }
    }
}
*/