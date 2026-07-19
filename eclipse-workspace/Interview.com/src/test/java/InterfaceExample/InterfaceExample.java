package InterfaceExample;

public class InterfaceExample {
	
	// Define the interface inside the class
    interface Greeting {
        void sayHello();
    }

    // Implement the interface in an inner class
    class EnglishGreeting implements Greeting {
        public void sayHello() {
            System.out.println("Hello!");
        }
    }

	
		
		 public static void main(String[] args) {
		        InterfaceExample example = new InterfaceExample();
		        
		        // Create object of the inner class that implements the interface
		        EnglishGreeting greeting = example.new EnglishGreeting();
		        greeting.sayHello(); // Output: Hello!
		
		
		  
		    }
		}


	


