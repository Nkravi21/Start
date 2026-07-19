package String;

public class RemoveDuplicateCharacter {

	public static void main(String[] args) {
		String s="I am Ravi Bhushan Kumar";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			boolean duplicate=false;
			if(ch==' ') {
				result+=ch;
			}
			for(int j=0;j<i;j++) {
				if(s.charAt(j)==ch) {
					duplicate=true;
					break;
				}
			}
			if(!duplicate) {
				result+=ch;
				
			}
		}
System.out.println(result+" ");
	}

}
/*Why do we write j < i?

Because we want to check only the characters that come before the current character to see if it is a duplicate.*/

/*
 * import java.util.*;

class Main {
    public static void main(String[] args) {
        String s = "I am Ravi Bhushan Bhushan Kumar";
        Set<Character> set = new HashSet<>();
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == ' ' || !set.contains(ch)) {
                result += ch;
                set.add(ch);
            }
        }

        System.out.println(result);
    }
}*/
/*import java.util.*;

class Main {
    public static void main(String[] args) {
        String s = "I am Ravi Bhushan Bhushan Kumar";

        LinkedHashMap<Character,Integer> has = new LinkedHashMap<>();
        String result = "";

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if(ch==' '){
                result += ch;
            }
            else if(!has.containsKey(ch)){
                has.put(ch,1);
                result += ch;
            }
        }

        System.out.print(result);
    }
}*/