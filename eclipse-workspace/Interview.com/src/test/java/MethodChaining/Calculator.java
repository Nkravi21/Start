package MethodChaining;

public class Calculator {
	
	  int result;
	
	public Calculator add(int value) {
		result=result+value;
		return this;
	}
	public Calculator subtract(int value) {
		result=result-value;
		return this;
	}
	public Calculator multiply(int value) {
		result=result*value;
		return this;
	}
	public Calculator printresult() {
		System.out.println("Result = " + result);
		return this;
	}
	
	

	public static void main(String[] args) {
		
         new Calculator().add(5).subtract(4).multiply(3).printresult();	}

}
