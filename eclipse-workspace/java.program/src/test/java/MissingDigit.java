
public class MissingDigit {

	public static void main(String[] args) {
		String s="1245";
		int n=6;
		for(int i=1;i<=n;i++) {
			boolean found=false;
			for(int j=0;j<s.length();j++) {
				char ch=s.charAt(j);
				if(i==ch-'0') {
					found=true;
					break;
				}
			}
			if(!found) {
				System.out.println(i+" ");
			}
			
		}

	  }

}
