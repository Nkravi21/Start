package String;

public class Occurence_of_sentence {

	public static void main(String[] args) {
		
		String s="I am a good boy";
		String[]s1=s.split(" ");//  String[]s1=s.split("\\s+");-if we have to remove multiple spaces;
		
	int	n=s1.length;
		for(int i=0;i<n;i++) {
			int count=1;
			for(int j=i+1;j<n;j++) {
				if(s1[i].equalsIgnoreCase(s1[j])) {
					count++;
					s1[j]=s1[n-1];
					j--;
					n--;
				}
			}
			System.out.println(s1[i] +" is "+count+"times");
		}

	}

}
