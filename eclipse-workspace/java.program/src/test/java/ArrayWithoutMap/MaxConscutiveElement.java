package ArrayWithoutMap;

public class MaxConscutiveElement {

	public static void main(String[] args) {
		int[]a= {1,0,1,2,1,1,2,2,1,2,2,2};
		int maxcount=0;
		int currcount=1;
		int maxele=a[1];
		for(int i=1;i<a.length;i++) {
			if(a[i]==a[i-1]) {
				currcount++;
			}
			else {
				currcount=1;
			}
			if(currcount>maxcount) {
				maxcount=currcount;
				maxele=a[i];
			}
		}
		System.out.println("maxcount is:"+currcount);
		System.out.println("maxele is:"+maxele);

	}

}
