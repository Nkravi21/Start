package Exception;

public class AdvanceException {
	
	public static void checkage(int age) throws Throwable {
		if(age<18) {
			throw new Exception("age must be 18 or older");
		}else {
			System.out.println("You are allowed");
		}
	}

	public static void main(String[] args) throws Throwable {
		try {
			checkage(15);
		}catch(Exception e) {
			System.out.println("exception caught:"+e.getMessage());
		}
		

	}

}
