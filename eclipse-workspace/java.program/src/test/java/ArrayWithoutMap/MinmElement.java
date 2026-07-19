package ArrayWithoutMap;

public class MinmElement {

	public static void main(String[] args) {
		int[]a= {4,5,4,8,1,7,8};
		int max=a[0];
		int min=a[1];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
			if(a[i]<min) {
				min=a[i];
			}
		}
		System.out.println("max is:"+max);
		System.out.println("min is:"+min);
		

	}

}
