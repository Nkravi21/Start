package string_word_based;

public class Covert_initial_letter_to_UpperCase {

	public static void main(String[] args) {
		String s="my name is ravi";
		
		String[]s1=s.split(" ");
		for(int i=0;i<s1.length;i++)
		{
			String s2=s1[i];
			char ch=s2.charAt(0);
			s2=Character.toUpperCase(ch)+s2.substring(1);
			System.out.print(s2+" ");
		}
		
	}

}
/*class Main {
    public static void main(String[] args) {
        String s="i love my india";
        String []s1=s.split(" ");
        String result="";
        for(int i=0;i<s1.length;i++){
            result+=s1[i].substring(0,1).toUpperCase()+s1[i].substring(1)+" ";
        }
        System.out.print(result);
    }
}

*/