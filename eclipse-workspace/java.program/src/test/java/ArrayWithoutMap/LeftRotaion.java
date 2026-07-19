package ArrayWithoutMap;

public class LeftRotaion {

	public static void main(String[] args) {
		int[]a= {1,5,4,8,7,9};
		int k=2;
		
		
		for(int i=0;i<=k;i++) {
			int temp=a[0];
		for(int j=0;j<a.length-1;j++) {
			a[j]=a[j+1];
		}
		a[a.length-1]=temp;
		
	}
		for(int num:a) {
			System.out.println(num);
		}
	
		
}
}