package ArrayWithoutMap;

import java.util.Arrays;

public class Shifted_Zeroes_in_OneSide {

	public static void main(String[] args) {
int []a= {1,5,0,7,0,9,4,8,0,0};
   int[]b=new int[a.length-1];
   int index =b.length-1;
		   for(int i=a.length-1;i>=0;i--) {
	  if(a[i]!=0) {
		  b[index--]=a[i];
	  }
  }
		   System.out.println(Arrays.toString(b));

	}

}
