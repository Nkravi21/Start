   package Exception;

import java.util.Scanner;

public class Custom {
	
	public static void checkage(int age) throws AgeNotallowedException {
		if(age<20) {
			throw new AgeNotallowedException("You must be 20 or older") ;
				
			
		}else {
			System.out.println("You are allowed");
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your age:");
		int age=sc.nextInt();
		try {
			checkage(age);
		}catch(AgeNotallowedException e) {
			System.out.println("exception caught:"+e.getMessage());
		}
		sc.close();
		
	}

}
class AgeNotallowedException extends Exception{
	AgeNotallowedException(String message){
		super(message);
	}
}