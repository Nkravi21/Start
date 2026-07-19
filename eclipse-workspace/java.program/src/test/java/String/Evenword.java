package String;

public class Evenword {

	public static void main(String[] args) {
		String s="I eat Pizza I eat  Burger";
        String[]s1=s.split(" ");
        String word="";
        String evenw="";
        for(int i=0;i<s1.length;i++){
            word="";
            for(int j=0;j<s1[i].length();j++){
                word=word+s1[i].charAt(j);
            }
            if(word.length()%2==0){
                evenw=word;
            }
        }
        System.out.print("evenword:"+evenw);
        
	}

}
