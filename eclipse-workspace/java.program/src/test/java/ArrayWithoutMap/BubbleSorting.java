package ArrayWithoutMap;

public class BubbleSorting {

	public static void main(String[] args) {
		int[]a= {1,5,4,8,7,9,7,6,1,2};
		int n=a.length;
		for(int i=0;i<n-1;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
			
			
		}
		for(int i=0;i<a.length;i++) {
			System.out.print(a[i]+" ");
		}
		
		

	}

}
