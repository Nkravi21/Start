package String;

public class CheckCharchterInanotherString {

	public static void main(String[] args) {
		String s1="selenium";
        String s2="ium";
        int matchindex=0;
        boolean found=false;
        
        for(int i=0;i<s1.length();i++) {
        	if(s1.charAt(i)==s2.charAt(matchindex)) {
        		matchindex++;
        		if(matchindex==s2.length()) {
        			found=true;
        			break;
        		}
        	}
        	
        }
        if(found==true) {
        	System.out.println( s2 + " is present in " + s1);
        }
        else {
        	System.out.println( s2 + " is  not present in " + s1);
        }

	}

}
