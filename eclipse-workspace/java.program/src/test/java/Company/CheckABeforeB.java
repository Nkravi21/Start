package Company;

public class CheckABeforeB {

	public static void main(String[] args) {
		String s="aaaaab";
		boolean flag=true;
		boolean bfound=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='b') {
				bfound=true;
			}
			if(bfound &&s.charAt(i)=='a') {
				flag=false;
				break;
			}
		}
System.out.println(flag);
	}

}
