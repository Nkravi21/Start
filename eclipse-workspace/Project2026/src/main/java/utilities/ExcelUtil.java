package utilities;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


import modeles.FlightBookingData;



public final class ExcelUtil {


    private static Workbook workbook;
    private static Sheet sheet;


    private ExcelUtil() {

    }



    public static void openExcel(String sheetName) {


        try {


            File file =
                    new File(Ipathconstant.excelfile_path);


            FileInputStream fis =
                    new FileInputStream(file);



            workbook =
                    WorkbookFactory.create(fis);



            sheet =
                    workbook.getSheet(sheetName);



            if(sheet == null) {

                throw new RuntimeException(
                        "Sheet not found : "
                        + sheetName);
            }



        } catch(Exception e) {


            throw new RuntimeException(
                    "Unable to open Excel File",
                    e);

        }

    }




    /**
     * Read Complete Excel Data
     */
    public static Object[][] getExcelData() {


        DataFormatter formatter =
                new DataFormatter();



        int rows =
                sheet.getPhysicalNumberOfRows();



        int cols =
                sheet.getRow(0)
                     .getPhysicalNumberOfCells();




        Object[][] data =
                new Object[rows-1][cols];




        for(int i=1;i<rows;i++) {


            for(int j=0;j<cols;j++) {



                data[i-1][j] =
                        formatter.formatCellValue(
                        sheet.getRow(i)
                             .getCell(j));

            }

        }


        return data;

    }







    /**
     * Convert Excel Row into Java Object
     */
    public static FlightBookingData getFlightBookingData(
            Object[] row) {



        return new FlightBookingData(


                row[1].toString(),  // TravellerName

                row[2].toString(),  // TripType

                row[3].toString(),  // PassengerType

                row[4].toString(),  // FromCity

                row[5].toString(),  // ToCity

                row[6].toString(),  // DepartureDate

                row[7].toString(),  // ReturnDate

                row[8].toString(),  // Adults

                row[9].toString(),  // Children

                row[10].toString(), // Infants

                row[11].toString(), // TravelClass

                row[12].toString(), // Supplier

                row[13].toString(), // Policy

                row[14].toString(), // LPO

                row[15].toString() , // DestinationPhoneNumber
                       row[16].toString()//traveltype

        );

    }






    public static void closeExcel() {


        try {


            if(workbook != null) {

                workbook.close();

            }


        } catch(IOException e) {


            throw new RuntimeException(
                    "Unable to close Excel",
                    e);

        }

    }


}