
public class MatchTargetElement {

	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,7};
		int target=6;
		boolean flag=false;
		System.out.println("Element is at index");
		for(int i=0;i<a.length;i++) {
			if(a[i]>=target) {
				System.out.println(i);
				flag=true;
				break;
			}
		}
        if(!flag) {
        	 System.out.println(a.length);
        }
	}

}
