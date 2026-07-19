package String;

public class MissingDigit {

	public static void main(String[] args) {
		String s="1245";
		int N=6;
		int[]x=new int[N+1];
		for(int i=0;i<s.length();i++) {
			int digit=s.charAt(i)-48;
			if(digit<=N) {
				x[digit]=1;
			}
		}
		for(int i=1;i<=N;i++) {
			if(x[i]==0) {
				System.out.println(i+" ");
			}
		}
	}

}
