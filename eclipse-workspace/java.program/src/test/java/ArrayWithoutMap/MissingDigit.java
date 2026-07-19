package ArrayWithoutMap;

public class MissingDigit {

	public static void main(String[] args) {
		
		int[]a= {1,2,5};
		int N=5;
		int[]x=new int[N+1];
		for(int i=0;i<a.length;i++) {
			x[a[i]]=1;
		}
		System.out.println("missing digit is");
		for(int i=1;i<=N;i++) {
			if(x[i]==0) {
				System.out.print(i+" ");
			}
		}

	}

}
