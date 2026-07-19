package ArrayWithoutMap;

public class ShiftedZeroesRightSide {

	public static void main(String[] args) {
	
		int[]a= {1,0,2,0,4,0,7};
		int []b=new int[a.length];
		int index=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]!=0) {
				b[index++]=a[i];
			}
		}
		for(int i=0;i<b.length;i++) {
			System.out.print(b[i]+" ");
		}
		

	}

}
