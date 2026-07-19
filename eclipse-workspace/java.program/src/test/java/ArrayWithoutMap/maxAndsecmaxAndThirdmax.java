package ArrayWithoutMap;

public class maxAndsecmaxAndThirdmax {

	public static void main(String[] args) {
		int[]a= {1,0,9,8,6};
		int max=a[0];
		int secmax=a[1];
		int thirdmax=a[2];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max ) {
				thirdmax=secmax;
				secmax=max;
				max=a[i];
			}
				else if(a[i]>secmax && a[i]!=max) {
					thirdmax=secmax;
					secmax=a[i];
					
				}
				else if(a[i]>thirdmax && a[i]!=max && max!=secmax) {
					thirdmax=a[i];
				}
		}
		System.out.println("max is:"+max);
		System.out.println("secmax is:"+secmax);
		System.out.println("thirdmax is:"+thirdmax);

	}

}
