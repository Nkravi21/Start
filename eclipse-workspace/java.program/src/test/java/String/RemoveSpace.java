package String;

public class RemoveSpace {

	public static void main(String[] args) {
		String s="I am a good boy";
		s=s.replaceAll("\\s*good\\s*"," ").trim();
		System.out.println(s);

	}

}
/*
 \\s* → matches spaces before and after "good"

" " → replaces with a single space

.trim() → removes any extra space at the start or end
*/
