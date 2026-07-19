package Constructor;

public class Overloading {

	 int id;
	    String name;

	    // Constructor 1: No parameters
	    Overloading() {
	        id = 0;
	        name = "Unknown";
	    }

	    // Constructor 2: One parameter
	    Overloading(int id) {
	        this.id = id;
	        name = "Unknown";
	    }

	    // Constructor 3: Two parameters
	    Overloading(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }

	    void display() {
	        System.out.println("ID: " + id + ", Name: " + name);
	    }
	
	
	
public static void main(String[] args) {
		
	Overloading ov=new Overloading();
	Overloading ov1=new Overloading(101);
	Overloading ov2=new Overloading(102,"ravi");
	ov.display();
	ov1.display();
	ov2.display();
		
		
		
		
		

	}

}
