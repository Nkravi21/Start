import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Genericutility.Excelutility;
import Genericutility.JavaUtility;
import io.restassured.http.ContentType;

public class CreateTest {


public JavaUtility ju=new JavaUtility();
@DataProvider
public Object[][]setdata() throws Throwable{
	Excelutility exe=new Excelutility();
	int rowcount=exe.rowcount("ShetetName");
	Object[][]obj=new Object[rowcount][3];
	for(int i=0;i<rowcount;i++) {
		obj[i][0]=exe.getdatafromexcel("ShetetName", i+1, 0);
		obj[i][1]=0;
		obj[i][2]=exe.getdatafromexcel("ShetetName", i+1, 1);
	}
	return obj;
}
@Test(dataProvider="setdata")
public void CreateprojectTest(String projectName,int teamsize,String status) {
	HashMap has=new HashMap();
	has.put("projectName", projectName+ju.getradomnumber());
	has.put(teamsize, teamsize);
	has.put(status, status);
	given().contentType(ContentType.JSON).body(has)
	.when().post("http://49.249.28.218:8091/addProject")
	.then().log().all();}
}
