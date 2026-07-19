import java.util.*;
public class ElementIsFoundPrintIndices {

	public static void main(String[] args) {
		int[]x= {1,5,4,5,4,5,4,5,4,7,8,6,8,7};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the element:");
		int element=sc.nextInt();
		boolean flag=false;
		System.out.println("indices  are:");
		for(int i=0;i<x.length;i++) {
			if(x[i]==element) {
				System.out.println(i+" ");
				flag=true;
			}
		}
		if(flag!=true) {
			System.out.print("Element is not found")
			;
		}

	}

}
