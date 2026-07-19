package ArrayWithoutMap;

public class Triplet {

	public static void main(String[] args) {
		
		 int a[]={0,1,2,1,1,1,1,5,7,2,2,2};
	        int countT=0;
	        System.out.println("Triplets are:");
	        for(int i=0;i<a.length-2;i++) {
	        	if(a[i]==a[i+1]&&a[i]==a[i+2]) {
	        		if((i==0||a[i-1]!=a[i])&&(i+3==a.length||a[i+3]!=a[i])){
	        			countT++;
	        			System.out.println(a[i]+" ");
	        		}
	        	}
	        	
	        }
	        System.out.println("Total count no of triplets:"+countT);
	}

}
/*class Main {
    public static void main(String[] args) {
       int a[]={0,1,2,1,1,1,5,7,2,2,2,2,1,1,1};
       int count=0;
       System.out.print("The triplets  ");
     for(int i=0;i<a.length-2;){
         if(a[i]==a[i+1]&&a[i]==a[i+2]){
             count++;
             System.out.print(a[i]+" ");
             i+=3;
         }else{
             i++;
         }
        
     }
     
     System.out.print("\nNo of triplets: "+count);
    }
}
 */
