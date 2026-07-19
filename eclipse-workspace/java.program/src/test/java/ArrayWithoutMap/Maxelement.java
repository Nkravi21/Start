package ArrayWithoutMap;

public class Maxelement {

	public static void main(String[] args) {
		int[]a= {1,4,5,7,8,6};
		int maxele=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>maxele) {
				maxele=a[i];
			}
		}
		System.out.println("max ele is:"+maxele);

	}

}
