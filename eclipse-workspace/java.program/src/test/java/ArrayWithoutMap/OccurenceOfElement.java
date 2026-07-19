package ArrayWithoutMap;

public class OccurenceOfElement {

	public static void main(String[] args) {
		int[]a= {1,5,4,3,1,4,2,4};
		int n=a.length;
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
			System.out.println(a[i]+" "+count+"times");
		}
		

	}

}
