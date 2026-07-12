package constants;

public final class FrameworkConstants {

    private FrameworkConstants() {
    }

    // Project Path
    public static final String PROJECT_PATH = System.getProperty("user.dir");

    // Config File
    public static final String CONFIG_FILE_PATH =
            PROJECT_PATH + "/src/main/resources/config.properties";

    // Excel File
    public static final String EXCEL_PATH =
    		 PROJECT_PATH + "/src/test/resources/Travel_Flight_Booking_TestData.xlsx";

    

    // Explicit Wait (Seconds)
    public static final int EXPLICIT_WAIT = 30;

    // Page Load Timeout
    public static final int PAGE_LOAD_TIMEOUT = 60;

    // Polling Time (Milliseconds)
    public static final int POLLING_TIME = 500;
}