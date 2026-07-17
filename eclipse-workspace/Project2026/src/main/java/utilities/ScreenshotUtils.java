package utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import Driver.Driverfactory;
import driver.DriverFactory;

public final class ScreenshotUtils {

    private ScreenshotUtils() {}

    public static String captureScreenshot(String testName) {

        String time =
                new SimpleDateFormat("ddMMyyyy_HHmmss")
                        .format(new Date());

        String path = System.getProperty("user.dir")
                + "/Screenshots/"
                + testName + "_"
                + time + ".png";

        File source = ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.FILE);

        File destination = new File(path);

        destination.getParentFile().mkdirs();

        try {

            Files.copy(source.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

        } catch (IOException e) {

            e.printStackTrace();

        }

        return path;
    }

}