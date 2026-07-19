package Abstraction;

public class AbstractClass {
	
	public static void main(String[] args) {
        AbstractClass example = new AbstractClass();

        // Using abstract class reference
        Animal dog = example.new Dog();
        Animal cat = example.new Cat();

        dog.makeSound(); // Output: Dog says: Woof Woof
        dog.eat();       // Output: This animal eats food.

        cat.makeSound(); // Output: Cat says: Meow Meow
        cat.eat();       // Output: This animal eats food.
    }

	    // Abstract class (cannot be instantiated)
	    abstract class Animal {
	        // Abstract method (no body)
	        abstract void makeSound();

	        // Concrete method (has body)
	        void eat() {
	            System.out.println("This animal eats food.");
	        }
	    }

	    // Dog class extends Animal and implements the abstract method
	    class Dog extends Animal {
	        @Override
	        void makeSound() {
	            System.out.println("Dog says: Woof Woof");
	        }
	    }

	    // Cat class extends Animal
	    class Cat extends Animal {
	        @Override
	        void makeSound() {
	            System.out.println("Cat says: Meow Meow");
	        }
	    }

	    
	}



