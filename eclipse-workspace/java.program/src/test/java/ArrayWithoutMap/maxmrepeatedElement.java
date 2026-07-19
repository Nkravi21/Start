package ArrayWithoutMap;

public class maxmrepeatedElement {

	public static void main(String[] args) {
		int[]a= {1,4,5,7,8,4,4};
		int n=a.length;
		int max=0;
		int maxele=a[0];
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
			if(count>max) {
				max=count;
				maxele=a[i];
			}
		}
		System.out.println(maxele+""+" is "+ max+" times");

	}

}
