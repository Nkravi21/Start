package basicProgram;

public class ChekPrime {

	public static void main(String[] args) {
		int n=17;
		int temp=0;
		for(int i=2;i<=n-1;i++) {
			if(n%i==0) {
				temp++;
				break;
			}
		}
		if(temp==0) {
			System.out.println("element is prime");
		}else {
			System.out.println("element is not prime");
		}

	}

}
