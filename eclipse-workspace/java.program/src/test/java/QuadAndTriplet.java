
public class QuadAndTriplet {
public static void main(String[] args) {
		
		int[] a = {5,5,5,1,2,1,1,1,1,2,2,2,2,3,3,3};
		
		int countT=0;
		int countQ=0;
		
		for(int i=0;i<a.length;i++)
		{
			int j=i;
			int count=1;
			
				while(j<a.length-1 && a[j]==a[j+1])
				{
					count++;
					j++;
				}
				
			if(count==3)
			{
				countT++;
				System.out.println(a[j]+" is "+count+" times");
			}
			else if(count==4)
			{
				countQ++;
				System.out.println(a[j]+" is "+count+" times");
			}
			i=j;
		}
		System.out.println("Quadrants: "+countQ);
		System.out.println("Triplets: "+countT);
		
		
	}

}
