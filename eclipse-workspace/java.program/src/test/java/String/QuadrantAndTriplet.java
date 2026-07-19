package String;

public class QuadrantAndTriplet {
	
	public static void main(String[] args) {
		
		int[] a = {1,2,1,1,1,1,2,2,2,2,3,3,3};
		
		int countT=0;
		int countQ=0;
		
		for(int i=0;i<a.length-3;i++)
		{
			
			if(a[i]!=a[i+1])
			{
				i+=2;
			}
			if(a[i]==a[i+1] && a[i]==a[i+2])
			{
				countT++;
				
				if(a[i]==a[i+3])
				{
					countT--;
					countQ++;
					System.out.println(a[i]+" is "+countQ+" times");
					i+=3;
				}
				System.out.println(a[i]+" is "+countT+" times");
			}
		}
	}

}
