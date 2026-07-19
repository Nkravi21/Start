package String;

public class FrequencyWithtMap {

	public static void main(String[] args) {
		 String s="saghdass";
	        int n=s.length();
	        
	        char[]s2=s.toLowerCase().toCharArray();
	        for(int i=0;i<n;i++){
	            int count=1;
	            for(int j=i+1;j<n;j++){
	                if(s2[i]==s2[j]){
	                    count++;
	                    s2[j]=s2[n-1];
	                    j--;
	                    n--;
	                }
	            }
	            System.out.println(s2[i]+"is"+count+"times");
	        }

	}

}
