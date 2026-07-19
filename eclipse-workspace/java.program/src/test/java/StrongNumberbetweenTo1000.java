
public class StrongNumberbetweenTo1000 {

	public static void main(String[] args) {
		System.out.println("The strong number between 1 to 1000");
		for(int i=1;i<=1000;i++) {
			if(isstrong(i)) {
				System.out.print(i+" ");
			}
		}

	}
	public static boolean isstrong(int num) {
		int orig=num;
		int sum=0;
		while(num>0) {
			int digit=num%10;
			sum+=factorial(digit);
			num=num/10;
		}
		return sum==orig;
		
		
		
	}
	public static int factorial(int num) {
		int fact=1;
		for(int i=1;i<=num;i++) {
			fact=fact*i;
		}
		return fact;
	}

}
