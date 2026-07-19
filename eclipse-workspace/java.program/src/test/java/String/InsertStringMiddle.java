package String;

public class InsertStringMiddle {

	public static void main(String[] args) {
		 String[] original = {"Apple", "Banana", "Cherry", "Date"};
		 String insert="Mango";
		 String[]result=new String[original.length+1];
		 int mid=original.length/2;
		 for(int i=0;i<mid;i++) {
			 result[i]=original[i];
		 }
		 result[mid]=insert;
		 for(int i=mid;i<original.length;i++) {
			 result[i+1]=original[i];
		 }
		 for(int j=0;j<result.length;j++) {
			 System.out.print(result[j]+" ");
		 }

	}

}
