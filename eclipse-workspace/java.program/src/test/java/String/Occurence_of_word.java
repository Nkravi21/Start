package String;

public class Occurence_of_word {

	public static void main(String[] args) {
		 String s="Iamagoodboy";
		 
		
	       String s1=s.toLowerCase();
	       char[]ch=s1.toCharArray();
	       int n=ch.length;
	       for(int i=0;i<n;i++){
	           int count=1;
	           for(int j=i+1;j<n;j++){
	               if(ch[i]==ch[j]){
	                   count++;
	                  ch[j]=ch[n-1];
	                  n--;
	                  j--;
	               }
	           }
	           System.out.println(ch[i]+"is"+count+"times");
	       }

	}

}
