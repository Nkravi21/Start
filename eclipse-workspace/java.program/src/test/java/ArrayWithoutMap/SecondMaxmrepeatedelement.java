package ArrayWithoutMap;

public class SecondMaxmrepeatedelement {

	public static void main(String[] args) {
		int[]a= {1,4,8,7,8,7,7,6};
		int n=a.length;
		int max=0;
		int secmax=0;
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
				secmax=max;
				max=count;
				
			}
			else if(count>secmax && count!=max) {
				secmax=count;
			}
		}
		System.out.println("max repeated:"+max);
		System.out.println("sec max repeated ele:"+secmax);
		

	}

}
