import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import Genericutility.IPathconstant;

import java.util.*;
public class DataFromUser {
//String name;
//String gender;
//int age;
	public static void main(String[] args) throws Throwable {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the name");
		String name=sc.nextLine();
		fetchdata(name);
		sc.close();
		

	}
	public static void fetchdata(String name) throws Throwable {
		FileInputStream fis=new FileInputStream(IPathconstant.excel_path1);
		Workbook wb=WorkbookFactory.create(fis);
		int rowcount=wb.getSheet("Interview1").getLastRowNum();
		for(int i=0;i<rowcount;i++) {
			Row row=wb.getSheet("Interview1").getRow(i+1);
			String name1=row.getCell(0).toString();
			if(name.equalsIgnoreCase(name1)) {
			int age=(int)row.getCell(1).getNumericCellValue();
			
			/*because numericCellvalue always gives result in double so 
			typecast here*/;
			
			String gender=row.getCell(2).toString();
			System.out.println(name1 + " is " + age + " " + gender);
			break;
			
			}
			
			
		}
		
		
	}

}
