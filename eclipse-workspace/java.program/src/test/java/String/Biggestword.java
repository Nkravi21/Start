package String;

public class Biggestword {

	public static void main(String[] args) {

		String s="My name is bhole";
	       int max=0;
	       String word="";
	       String biggestword="";
	       String []s1=s.split(" ");
	       for(int i=s1.length-1;i>=0;i--){
	    	   word=s1[i];//If you don’t reset word, it will keep accumulating characters from all words.


	          
	               //System.out.print(s1[i].charAt(j));
	        	   
	           
	           
	          // if(max<s1[i].length()){
//	           if(max<s1[i].length()){
//	               max=s1[i].length();
//	               biggestword=s1[i];
//	           }
	           if(max<word.length()) {
	        	   max=word.length();
	        	   biggestword=word;
	           }
	           
	       }
	       System.out.println("biggestword is:"+biggestword);
	}

}
