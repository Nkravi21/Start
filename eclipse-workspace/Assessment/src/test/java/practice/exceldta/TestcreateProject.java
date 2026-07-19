package practice.exceldta;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import genricutility.ExcelUtility;
import genricutility.JavaUtility;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class TestcreateProject {
	public JavaUtility  ju = new JavaUtility();
	@DataProvider
	public Object[][] setdata() throws Throwable {
		ExcelUtility exe=new ExcelUtility();
		int rowcount=exe.rowcount("Asses1");
		Object[][]obj=new Object[rowcount][3];
		for(int i=0;i<rowcount;i++) {
			obj[i][0]=exe.getdatafromexcelsheet("Asses1", i+1, 0);
			obj[i][1]=0;
			obj[i][2]=exe.getdatafromexcelsheet("Asses1", i+1, 2);
		}
		return obj;
	}
	@Test(dataProvider="setdata")
	public void createprojectTest(String projetName,int teamsize,String status) {
		
		
		
		HashMap has=new HashMap();
		has.put("projectName", projetName+ju.getRandomNumber());
		has.put("teamSize",teamsize);
		has.put("createdBy", "ravi");
		has.put("status", status);
		given().contentType(ContentType.JSON).body(has)
		.when().post("http://49.249.28.218:8091/addProject")
		.then().log().all();
		
		
		
	}

}
