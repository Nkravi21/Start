package String;

public class InsertParticularElement {

	public static void main(String[] args) {
		String[] original = {"Apple", "Banana", "Cherry", "Date"};
        String insert="Mango";
       int index=1;
       String[]result=new String[original.length+1];
       for(int i=0;i<1;i++){
           result[i]=original[i];
       }
       result[1]=insert;
       for(int i=1;i<original.length;i++){
           result[i+1]=original[i];
       }
       for(int i=0;i<result.length;i++){
           System.out.print(result[i]+" ");
       }

	}

}
