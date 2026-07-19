
public class QuadrantCheck {

	public static void main(String[] args) {
	  
		
		int[]a={1, 0, 1, 1, 0, 7, 7, 7, 7, 0, 1, 1, 0, 9, 9, 9, 9, 5, 4, 2, 6, 6, 6, 0, 1, 5, 5, 5, 5};
		for(int i=0;i<a.length-3;i++) {
			if(a[i]==a[i+1]&&a[i]==a[i+2]&&a[i]==a[i+3]) {
				System.out.println("Quadrant found:"+a[i]+" index:"+i);
				i+=3;
			}
		}

	}

}
