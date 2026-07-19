  package basicProgram;

public class PowerofAnumber {

	public static void main(String[] args) {
		int number=3;
		int power=5;
		int product=1;
		for(int i=0;i<power;i++) {
			product=product*number;
		}
System.out.println("The result is:"+product);
	}

}
