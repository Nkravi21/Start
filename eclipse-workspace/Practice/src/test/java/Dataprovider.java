import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider {
	@Test(dataProvider ="setdata")
	public void createTest(String Firstname,String Lastname) {
		System.out.println ("name is:"+Firstname+"\nLastname:"+Lastname);
		
	}
	
	
	
	
	
	
	@DataProvider
	public Object[][] setdata(){
		Object[][]obj=new Object[3][2];
		obj[0][0]="Ram";
		obj[0][1]="shyam";
		obj[1][0]="rohan";
		obj[1][1]="sheetal";
		obj[2][0]="ruman";

		return obj;
		
	}

}
