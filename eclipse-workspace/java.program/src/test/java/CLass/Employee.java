package CLass;

public class Employee {
	String name;
	int id;

	public static void main(String[] args) {
		Employee e=new Employee();
		e.setvalue("amrita", 1234);
		e.display();
		

	}
	public void setvalue(String n,int i) {
		name=n;
		id=i;
	}
public void display() {
	System.out.println("name is:"+name);
	System.out.println("id is:"+id);
}
}
