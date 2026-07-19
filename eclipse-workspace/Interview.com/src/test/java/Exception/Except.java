package Exception;

public class Except {

	public static void main(String[] args) {
		int a=10;
		int b=0;
		int result;
		try {
			result=a/b;
		}catch(ArithmeticException e) {
			System.out.println("error");
		}finally {
			System.out.println("exception occurs");
		}
		System.out.println("program continues");
		

	}

}
