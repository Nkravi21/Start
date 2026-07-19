package String;

public class RemoveDuplicateString {

	public static void main(String[] args) {
		String s="I am Ravi I am";
		String[]s1=s.split(" ");
		int n=s1.length;
		for(int i=0;i<n;i++) {
			int count=1;
			for(int j=i+1;j<n;j++) {
				if(s1[i].equalsIgnoreCase(s1[j])) {
					s1[j]=s1[n-1];
					j--;
					n--;
				}
			}
			System.out.print(s1[i]+" ");
		}

	}

}
