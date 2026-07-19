import java.util.*;
public class StrongNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int orig=num;
		int sum=0;
		while(num>0) {
			int digit=num%10;
			sum+=factorial(digit);
			num=num/10;
		}
		if(sum==orig) {
			System.out.println("The number is strong");
		}else {
			System.out.println("The number is not stromng");
		}

	}
	public static int factorial(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
		}
		
	
		return fact;

}
	
}
