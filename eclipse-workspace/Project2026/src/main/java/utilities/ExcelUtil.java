package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import constants.FrameworkConstants;
import models.FlightBookingData;

public final class ExcelUtil {

    private static Workbook workbook;
    private static Sheet sheet;

    private ExcelUtil() {
    }

    /**
     * Open Excel Sheet
     */
    public static void openExcel(String sheetName) {

        File file = new File(FrameworkConstants.EXCEL_PATH);

        
        try (FileInputStream fis = new FileInputStream(file)) {

            workbook = WorkbookFactory.create(fis);

            System.out.println("========= Available Sheets =========");

            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                System.out.println(workbook.getSheetName(i));
            }

            System.out.println("====================================");

            sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found : " + sheetName);
            }

        } catch (Exception e) {

            throw new RuntimeException(
                "Unable to open Excel File : " + FrameworkConstants.EXCEL_PATH,
                e
            );
        }
    }
    /**
     * Read Cell Data
     */
    public static String getCellData(int rowNum, int cellNum) {

        DataFormatter formatter = new DataFormatter();

        Row row = sheet.getRow(rowNum);

        if (row == null) {
            return "";
        }

        return formatter.formatCellValue(row.getCell(cellNum));
    }
    /**
     * Total Rows
     */
    public static int getRowCount() {

        return sheet.getLastRowNum();

    }

    /**
     * Total Columns
     */
    public static int getColumnCount() {

        return sheet.getRow(0).getLastCellNum();

    }

    /**
     * Close Excel
     */
    
    public static void closeExcel() {

        try {

            if (workbook != null) {
                workbook.close();
            }

        } catch (IOException e) {

            throw new RuntimeException("Unable to close Excel file.", e);

        }
    }
        
        /**
         * Read Cell Data using Test Case ID and Column Name
         */
        public static String getCellData(String testCaseId, String columnName) {

            DataFormatter formatter = new DataFormatter();

            int rowNumber = -1;
            int columnNumber = -1;

            // Find Test Case Row
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                String tcid = formatter.formatCellValue(sheet.getRow(i).getCell(0));
                System.out.println("Excel TCID = [" + tcid + "]");

                if (tcid.trim().equalsIgnoreCase(testCaseId.trim())){
                    rowNumber = i;
                    break;
                }
            }

            if (rowNumber == -1) {
                throw new RuntimeException("Test Case ID not found : " + testCaseId);
            }

            // Find Column
            Row headerRow = sheet.getRow(0);

            for (int j = 0; j < headerRow.getLastCellNum(); j++) {

                String header = formatter.formatCellValue(headerRow.getCell(j));

                if (header.equalsIgnoreCase(columnName)) {
                    columnNumber = j;
                    break;
                }
            }

            if (columnNumber == -1) {
                throw new RuntimeException("Column not found : " + columnName);
            }

            return formatter.formatCellValue(
                    sheet.getRow(rowNumber).getCell(columnNumber));
        }
    
    
    public static FlightBookingData getFlightBookingData(String testCaseId) {

        FlightBookingData data = new FlightBookingData();

        data.setTripType(getCellData(testCaseId, "TripType"));
        data.setFromCity(getCellData(testCaseId, "FromCity"));
        data.setToCity(getCellData(testCaseId, "ToCity"));
        data.setDepartureDate(getCellData(testCaseId, "DepartureDate"));
        data.setReturnDate(getCellData(testCaseId, "ReturnDate"));

        data.setAdults(Integer.parseInt(getCellData(testCaseId, "Adults")));
        data.setChildren(Integer.parseInt(getCellData(testCaseId, "Children")));
        data.setInfants(Integer.parseInt(getCellData(testCaseId, "Infants")));

        data.setCabinClass(getCellData(testCaseId, "CabinClass"));

        return data;
    }
    }