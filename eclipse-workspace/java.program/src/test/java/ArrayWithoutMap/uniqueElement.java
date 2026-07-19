package ArrayWithoutMap;

public class uniqueElement {

	public static void main(String[] args) {
int[]a= {1,5,4,5,7,9,3,4,7};
System.out.println("The uniwue elemet is");
  int n=a.length;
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
	  if(count==1) {
		  System.out.print(a[i]+" ");
	  }
  }
	}

}
