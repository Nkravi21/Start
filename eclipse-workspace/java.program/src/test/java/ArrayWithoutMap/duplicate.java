package ArrayWithoutMap;

public class duplicate {

	public static void main(String[] args) {
		int[]a= {1,5,4,8,7,8,7};
		int n=a.length;
		System.out.println("duplicate elements are");
		for(int i=0;i<n;i++) {
			int count=1;
			for(int j=i+1;j<n;j++) {
				if(a[i]==a[j]) {
					count++;
					a[j]=a[n-1];
					j--;
					n--;
				}
			}
			if(count>1) {
				System.out.print(a[i]+" ");
			}
		}

	}

}
