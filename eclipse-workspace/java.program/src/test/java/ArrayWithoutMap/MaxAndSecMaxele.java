package ArrayWithoutMap;

public class MaxAndSecMaxele {

	public static void main(String[] args) {
		int[]a= {1,4,5,7,8,9};
		int maxele=a[0];
		int secmaxele=a[1];
		for(int i=0;i<a.length;i++) {
			if(a[i]>maxele) {
				secmaxele=maxele;
				maxele=a[i];
			}
			else if(a[i]>secmaxele && a[i]!=maxele) {
				secmaxele=a[i];
			}
			
		}
		System.out.println("max ele is:"+maxele);
		System.out.println("secmax ele is:"+secmaxele);
	}

}
