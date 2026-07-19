package Overridden;

public class OverrideMethod {

	public static void main(String[] args) {
		  //Animal animal = new Animal();
	        Animal cat = new Cat();
	        Animal dog = new Dog();

	        cat.speak();  // Output: cat
	        cat.speak();     // Output: cat
	        dog.speak();     // Output: dog
	        cat.mute();
	        dog.mute();
	    }
	}

	abstract class Animal {
	    public abstract void speak() ;
	       
	    
	public void mute() {
		System.out.println("mute");
	}
	}
	

	class Cat extends Animal {
	    
	    public void speak() {
	        System.out.println("cat");
	    }
	    public void mute() {
	    	System.out.println("mim");
	    }
	}

	class Dog extends Animal {
	    @Override
	    public void speak() {
	        System.out.println("dog");
	    }
	}
