package CLass;

public class Car {
	String name;
	int id;
	double price;
	Car(String name,int id,double price){
		this.name=name;
		this.id=id;
		this.price=price;
	}
public void display() {
	System.out.println("name is :"+name);
	System.out.println("id is :"+id);
	System.out.println("price is:"+price);
}
	public static void main(String[] args) {
		Car c=new Car("Alto",123,45645.25);
		c.display();

	}

}
