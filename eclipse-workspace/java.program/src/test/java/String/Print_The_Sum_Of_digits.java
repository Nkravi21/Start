 package String;

public class Print_The_Sum_Of_digits {

	public static void main(String[] args) {
	      String s="rsravi7098";
	      int sum=0;
	      for(int i=0;i<s.length();i++)
	      {
	    	  char ch=s.charAt(i);
	    	  if(ch>='0'&&ch<='9') {
	    		  sum=sum+ch-48;
	    	  }
	      }
	      System.out.println(sum);
	}

}
/*class Main {
    public static void main(String[] args) {
       String s="rsravi7098";
       int sum=0;
       for(int i=0;i<s.length();i++){
           char ch=s.charAt(i);
          if(ch>='a'&& ch<='z' ||ch>='A'&& ch<='Z'){
               sum+=ch-48;
           }
       }
       System.out.print(sum+" ");
    }
}*/