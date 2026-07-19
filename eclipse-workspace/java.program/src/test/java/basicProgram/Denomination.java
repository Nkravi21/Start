package basicProgram;

public class Denomination {

	public static void main(String[] args) {
		int n=2888;
		int []notes= {2000,1000,500,200,100,50,20,10,5,1};
		for(int i=0;i<notes.length;i++) {
			int deno=n/notes[i];
	          if(deno>0)
	              System.out.println(notes[i]+" :"+deno);
	              n=n%notes[i];
			
		}
		

	}

}
