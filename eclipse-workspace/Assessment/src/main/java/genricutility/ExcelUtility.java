package genricutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getdatafromexcelsheet(String sheetname,int row,int cell) throws Throwable, Throwable {
		FileInputStream fis=new FileInputStream("C:\\Users\\Ravi\\eclipse-workspace\\Assessment\\src\\test\\resources\\testdata\\Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data=wb.getSheet(sheetname).getRow(row).getCell(cell).getStringCellValue();
		return data;
		
	}
	public int rowcount(String sheetname) throws Throwable {
		FileInputStream fis=new FileInputStream("C:\\Users\\Ravi\\eclipse-workspace\\Assessment\\src\\test\\resources\\testdata\\Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowcount=wb.getSheet(sheetname).getLastRowNum();
		
		return rowcount;
		
	}

	public void setdataintoexcel(String sheetname,int row,int cell,String data) throws Throwable {
		FileInputStream fis=new FileInputStream("C:\\Users\\Ravi\\eclipse-workspace\\Assessment\\src\\test\\resources\\testdata\\Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		
		FileOutputStream fos=new FileOutputStream("C:\\Users\\Ravi\\eclipse-workspace\\Assessment\\src\\test\\resources\\testdata\\Book1.xlsx");
		wb.write(fos);
		wb.close();
		

	}

}
