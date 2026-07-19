package RedBus;

import java.io.File;
import java.io.IOException;
import java.util.*;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchDatFromExcelSheet {
	String name;
	String age;
	String gender;

	public static void fetchdata(String name) throws Throwable, IOException {

		File fis = new File(".\\src\\test\\resources\\Book2.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Interview1");
		int count = sh.getLastRowNum();
		for (int i = 0; i < count; i++) {
			Row row = wb.getSheet("Interview1").getRow(i + 1);
			String name1 = row.getCell(0).getStringCellValue();
			if (name1.equalsIgnoreCase(name)) {
				int age = (int) row.getCell(1).getNumericCellValue();
				String gender = row.getCell(2).getStringCellValue();
				System.out.println(name1 + " is " + age + " " + gender);
				break;
			}

		}

	}

	public static void main(String[] args) throws IOException, Throwable {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name:");
		String name1 = sc.nextLine();
		fetchdata(name1);
		sc.close();

	}

}
