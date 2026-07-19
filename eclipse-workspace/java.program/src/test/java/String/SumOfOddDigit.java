package String;

public class SumOfOddDigit {

	public static void main(String[] args) {
		String s = "24356fg345";
		int sum=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='3'||ch=='5') {
				sum=sum+ch-48;
			}
		}
		System.out.println(sum);

	}

}
/*class Main {
    public static void main(String[] args) {
        String s="24356fg345";
        int sum=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int Digit=ch-48;
                if(Digit%2!=0){
                    sum=sum+Digit;
                }
            }
        }
        System.out.print(sum);
    }
}
*/