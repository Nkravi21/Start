package String;

public class Reverse_PartiCular_word {

	public static void main(String[] args) {
		String s="I am from Banglore";
		String[] s1=s.split(" ");
		String rev="";
		for(int i=0;i<s1.length;i++) {
			if(i==2) {
				for(int j=s1[i].length()-1;j>=0;j--) {
					System.out.print(s1[i].charAt(j));
					
				}
			}
			else {
					for(int j=0;j<s1[i].length();j++) {
					System.out.print(s1[i].charAt(j));
					
				}
				
			}
			System.out.print(" ");
		}

	}

}
