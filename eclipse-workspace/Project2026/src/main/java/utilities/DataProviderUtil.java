package utilities;

import org.testng.annotations.DataProvider;

import modeles.FlightBookingData;


public class DataProviderUtil {


    @DataProvider(name = "flightData")
    public Object[][] flightData() {


        ExcelUtil.openExcel("FlightSearchData");


        Object[][] excelData =
                ExcelUtil.getExcelData();



        Object[][] testData =
                new Object[excelData.length][1];



        for(int i = 0; i < excelData.length; i++) {


            testData[i][0] =
                    ExcelUtil.getFlightBookingData(excelData[i]);

        }



        ExcelUtil.closeExcel();


        return testData;

    }

}