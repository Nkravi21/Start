package ArrayWithoutMap;

public class RightRotation {

	public static void main(String[] args) {
		int[]a= {1,5,8,7,9};
		int k=3;
		for(int i=0;i<k;i++) {
			int temp=a[a.length-1];
			for(int j=a.length-1;j>0;j--) {
				a[j]=a[j-1];
			}
			a[0]=temp;
		}
		for(int num:a) {
			System.out.print(num+" ");
		}
	}

}
