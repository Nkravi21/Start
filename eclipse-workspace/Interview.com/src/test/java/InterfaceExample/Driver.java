package InterfaceExample;

public class Driver {

	public static void main(String[] args) {
		Vechile v1=new ElectricCar();
         v1.start();
         v1.stop();
         System.out.println("==============");
         
         Car c1=(Car)v1;
        c1.openngate();
        c1.start();
        c1.stop();
        System.out.println("=============");
        
        ElectricCar e1=(ElectricCar)c1;
        e1.start();
        e1.stop();
        
        
        
        System.out.println("=============");
	}

}
