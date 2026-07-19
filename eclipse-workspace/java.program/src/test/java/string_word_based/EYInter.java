package string_word_based;

public class EYInter {

	public static void main(String[] args) {
    String s="I eat burger i eat pizza";
    String []s1=s.split(" ");
    String temp=s1[s1.length-1];
    s1[s1.length-1]=s1[2];
    s1[2]=temp;
    String result="";
    for(int i=0;i<s1.length;i++) {
    	result=result+s1[i];
    	if(i!=s1.length-1) {
    		result=result+" ";
    	}
    	
    }
    System.out.print(result);

	}

}
