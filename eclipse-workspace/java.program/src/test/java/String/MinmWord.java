package String;

public class MinmWord {

	
	    public static void main(String[] args) {
	       String s="It is Ravi Bhushan";
	      String []s1=s.split(" ");
	      int minl=s1[2].length();
	      String min=s1[2];
	      for(int i=0;i<s1.length;i++){
	          
	              if(s1[i].length()<minl){
	                  minl=s1[i].length();
	                  min=s1[i];
	              
	          }
	      }
	     for(int i=0;i<s1.length;i++){
	         if(s1[i].length()==minl){
	             System.out.print(s1[i]+" ");
	         }
	     }
	    
	      
	    }
	}
/*class Main {
    public static void main(String[] args) {
        String s="My st name ra ravighte";
        String[]s1=s.split(" ");
        int min=s1[2].length();
        String minm="";
        for(int i=0;i<s1.length;i++){
            if(s1[i].length()<min){
                min=s1[i].length();
                minm=s1[i];
            }
        }
        for(int i=0;i<s1.length;i++){
            if(s1[i].length()==min){
                System.out.println(s1[i]);
            }
        }
        System.out.println("minm word:"+minm);
    }
}*/