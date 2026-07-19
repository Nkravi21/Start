import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import Genericutility.IPathconstant;

public class DaraFetch {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis=new FileInputStream(IPathconstant.excel_path);
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		int lastrow=sh.getLastRowNum();
		for(int i=0;i<lastrow;i++) {
			Row row=wb.getSheet("Sheet1").getRow(i);
		    String data1=row.getCell(0).toString();
		    String data2=row.getCell(1).toString();
		     System.out.println(data1);
		     System.out.println(data2);

		}
		
		
		
	}

}
