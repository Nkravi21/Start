package ArrayWithoutMap;

public class DuplicateIndex {

	public static void main(String[] args) {
		 int[]a= {12,4,5,18,4,12,15,4,12,15};
	        int n=a.length;
	        for(int i=0;i<n;i++){
	            
	            for(int j=i+1;j<n;j++){
	                if(a[i]==a[j]){
	                    System.out.print(j+" ");
	                    break;
	                }
	            }
	        }
	}

}
