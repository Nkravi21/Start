
public class TripletandQadrant {
	
	    public static void main(String[] args) {

	        int[] a = {5,5,5,1,2,1,1,1,1,2,2,2,2,3,3,3};

	        boolean foundT=false;
	        boolean foundQ=false;

	        System.out.print("Quadrants are: ");

	        for(int i=0;i<a.length;i++){

	            // Quadruplet
	            if(i<=a.length-4 && a[i]==a[i+1] && a[i]==a[i+2] && a[i]==a[i+3]){
	                System.out.print(a[i]+" ");
	                foundQ=true;
	                i=i+3; // skip checked elements
	            }

	        }

	        System.out.print("\nTriplets are: ");

	        for(int i=0;i<a.length;i++){

	            if(i<=a.length-3 && a[i]==a[i+1] && a[i]==a[i+2]
	            && (i+3>=a.length || a[i]!=a[i+3])){
	                System.out.print(a[i]+" ");
	                foundT=true;
	                i=i+2;
	            }

	        }

	        if(!foundQ)
	        System.out.println("No Quadrant found");

	        if(!foundT)
	        System.out.println("No Triplet found");
	    }
	}

