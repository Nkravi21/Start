package Genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excelutility {

	public  String getdatafromexcel(String SheetName,int rownum,int cell) throws Throwable {
		FileInputStream fis=new FileInputStream(IPathconstant.excel_path);
	Workbook	wb=WorkbookFactory.create(fis);
	            String data=wb.getSheet(SheetName).getRow(rownum).getCell(cell).getStringCellValue();
		
		
		
		return data;

	}
	public  int rowcount(String sheetName) throws Throwable {
		FileInputStream fis=new FileInputStream(IPathconstant.excel_path);
		Workbook wb = WorkbookFactory.create(fis);
		int rowcount = wb.getSheet(sheetName).getLastRowNum();
		return rowcount;
		
	}
	public static void setdataintoExcel(String SheetName,int row,int cell,String data) throws Throwable {
		FileInputStream fis=new FileInputStream(IPathconstant.excel_path);
		Workbook wb=WorkbookFactory.create(fis);
		FileOutputStream fos=new FileOutputStream(IPathconstant.excel_path);
		wb.write(fos);
		wb.close();
				
	}

}
