package Abstraction;

public class Interface {
	
	
	    // Interface (provides abstraction)
	    interface Animal {
	        void makeSound();  // abstract method
	    }

	    // Dog class implements Animal
	    class Dog implements Animal {
	        public void makeSound() {
	            System.out.println("Dog says: Woof Woof");
	        }
	    }

	    // Cat class implements Animal
	    class Cat implements Animal {
	        public void makeSound() {
	            System.out.println("Cat says: Meow Meow");
	        }
	    }

	    public static void main(String[] args) {
	    	Interface example = new Interface();

	        // Using abstraction (Animal reference)
	        Animal dog = example.new Dog();
	        Animal cat = example.new Cat();

	        dog.makeSound(); // Output: Dog says: Woof Woof
	        cat.makeSound(); // Output: Cat says: Meow Meow
	    }
	}

	


