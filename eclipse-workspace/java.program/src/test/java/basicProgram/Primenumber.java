package basicProgram;

public class Primenumber {

	public static void main(String[] args) {
		for(int i=2;i<=100;i++) {
			int temp=0;
			for(int j=2;j<=i-1;j++) {
				if(i%j==0) {
					temp++;
					break;
				}
			}
			if(temp==0) {
				System.out.println(i+" ");
			}
		}

	}

}
