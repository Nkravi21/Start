package ArrayWithoutMap;

import java.util.Arrays;

public class SumOfTwoArray {

	public static void main(String[] args) {
		int[]a= {1,5,4};
		int[]b= {2,3,4,5};
		int maxlength=Math.max(a.length,b.length);
		int []result=new int[maxlength];
		for(int i=0;i<maxlength;i++) {
			int valA=0;
			int valB=0;
			if(i<a.length) {
				valA=a[i];
			}
			if (i<b.length) {
				valB=b[i];
				
			}
			result[i]=valA+valB;
		}
		for(int i=0;i<result.length;i++) {
			System.out.print(result[i]);
			if(i<result.length-1) {
				System.out.print(",");
			}
		}

	}

}
