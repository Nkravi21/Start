package basicProgram;

public class FibinaccoSeries {

	public static void main(String[] args) {
		int a=0;
		int b=1;
		
		for(int i=0;i<10;i++) {
			System.out.print(a+" ");
			int c=a+b;
			a=b;
			b=c;
		}

	}

}
