import org.apache.poi.ss.usermodel.Row;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Genericutility.Excelutility;

public class Dataprovider1 {
	
	@Test(dataProvider="setdata")
	public void createTest(String FN,String LN) {
		System.out.println("First name is:"+""+FN+""+"LastName is:"+""+LN);
	}


@DataProvider
public Object[][] setdata() throws Throwable{
	Excelutility exe=new Excelutility();
	int rowcount=exe.rowcount("Sheet1");
	Object[][]obj=new Object[rowcount][2];
	for(int i=0;i<rowcount;i++) {
		obj[i][0]=exe.getdatafromexcel("Sheet1", i+1,0);
		obj[i][1]=exe.getdatafromexcel("Sheet1", i+1,1);
		
		
	}
	return obj;
}
}