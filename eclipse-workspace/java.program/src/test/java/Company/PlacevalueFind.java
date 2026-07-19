package Company;

public class PlacevalueFind {

	public static void main(String[] args) {
		String s="4548";
		int[]s1=new int[s.length()];
		int placevalue=1;
		for(int i=1;i<s.length();i++) {
			placevalue=placevalue*10;
		}
		for(int j=0;j<s.length();j++) {
			int digit=s.charAt(j)-'0';
			s1[j]=digit*placevalue;
			placevalue=placevalue/10;
			
		}
		for(int i=0;i<s1.length;i++) {
			System.out.print(s1[i]+" ");
		}

	}

}
