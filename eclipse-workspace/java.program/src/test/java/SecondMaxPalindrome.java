
public class SecondMaxPalindrome {

	public static void main(String[] args) {


        String s="madam";
        
        int maxlength=0;
        int secmaxl=0;
        String max="";
       
        String secondbig="";
       
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
                String rev="";
               String s1=s.substring(i,j);
               for(int k=0;k<s1.length();k++){
                   rev=s1.charAt(k)+rev;
               }
     if(rev.equalsIgnoreCase(s1)){
         if(maxlength<s1.length())
         {
             secmaxl = maxlength;
             maxlength  = s1.length();
             secondbig = max;
             max = s1;
             }
             
             else if(maxlength>s1.length() && secmaxl<s1.length() )
             {
                 secondbig = s1;
                 secmaxl = s1.length();
                 
             }
             
               }
            }
        }
        System.out.println(max);
        System.out.print(secondbig);
    }
}

	


