import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import Genericutility.IPathconstant;

public class CreateTestt {

	public static void main(String[] args) throws Throwable {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name");
		String name=sc.nextLine();
		fetchdata(name);
		sc.close();
		

	}
	public static void fetchdata(String name) throws Throwable {
	FileInputStream fis=new FileInputStream(IPathconstant.excel_path1);
	Workbook wb = WorkbookFactory.create(fis);
	int rowcount=wb.getSheet("interview1").getLastRowNum();
	for(int i=0;i<rowcount;i++) {
		Row row =wb.getSheet("interview1").getRow(i+1);
		String name1=row.getCell(0).toString();
		if(name1.equalsIgnoreCase(name)) {
			int age=(int)row.getCell(1).getNumericCellValue();
			String gender=row.getCell(2).toString();
			System.out.println(name1+" "+age+" "+gender);
		}
	}
	
	}

}
