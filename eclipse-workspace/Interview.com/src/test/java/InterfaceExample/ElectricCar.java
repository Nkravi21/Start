package InterfaceExample;

public class ElectricCar implements Car {

	@Override
	public void start() {
		System.out.println("Electric car is starting");
		
	}

	@Override
	public void stop() {
		System.out.println("Electric car is stoping");
		
	}

	

	@Override
	public void openngate() {
		System.out.println("Electric car is open the gate");
		
	}
	

}
