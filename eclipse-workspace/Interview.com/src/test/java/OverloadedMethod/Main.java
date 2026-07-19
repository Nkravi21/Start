 package OverloadedMethod;


public class Main {

	public static void main(String[] args) {
		Calculator cal=new Calculator();
	              cal.add(5,3);	
	
		 cal.add(3.5,5.4);
		
		cal.add(5, 6, 7);

	}
}

	class Calculator {
		public static void add(int a,int b) {
			int sum=a+b;
			System.out.println(sum);
			
		}
		public static void add(int a,int b, int c) {
		int sum1= a+b+c;
		
		System.out.println(sum1);
		}
		public static void add(double a,double b) {
			double sum2=a+b;
			
			System.out.println(sum2);
		}
	
	
}
	