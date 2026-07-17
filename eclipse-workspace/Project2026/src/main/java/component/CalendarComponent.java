package component;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Base.BasePage;
import utilities.WebDriverUtility;

public class CalendarComponent extends BasePage {

    private WebDriverUtility webDriverUtility;

    public CalendarComponent(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        webDriverUtility = new WebDriverUtility(driver);
    }

    //========================================================
    // Calendar WebElements
    //========================================================

    // Departure Date TextBox
    @FindBy(id = "txtDepartureDate")
    private WebElement departureDateTxt;

    // Return Date TextBox
    @FindBy(id = "txtReturnDate")
    private WebElement returnDateTxt;

    // Current Displayed Month
    @FindBy(xpath = "(//div[@class='datepick-month-header'])[1]")
    private WebElement currentMonth;

    // Next Displayed Month
    @FindBy(xpath = "(//div[@class='datepick-month-header'])[2]")
    private WebElement nextDisplayedMonth;

    // Next Month Button
    @FindBy(xpath = "//a[@title='Show the next month']")
    private WebElement nextMonthBtn;

    // Previous Month Button
    @FindBy(xpath = "//a[@title='Show the previous month']")
    private WebElement previousMonthBtn;

    //========================================================
    // Calendar Actions
    //========================================================

    public void openDepartureCalendar() {

        webDriverUtility.switchToHomeFrame();
        webDriverUtility.waitForClickable(departureDateTxt);
        departureDateTxt.click();
    }

    public void openReturnCalendar() {

        webDriverUtility.switchToHomeFrame();
        webDriverUtility.waitForClickable(returnDateTxt);
        returnDateTxt.click();
    }

    public void clickNextMonth() {

        webDriverUtility.waitForClickable(nextMonthBtn);
        nextMonthBtn.click();
    }

    public void clickPreviousMonth() {

        webDriverUtility.waitForClickable(previousMonthBtn);
        previousMonthBtn.click();
    }

    public String getCurrentMonth() {

        return currentMonth.getText().trim();
    }

    public String getNextDisplayedMonth() {

        return nextDisplayedMonth.getText().trim();
    }

    //========================================================
    // Business Methods
    //========================================================

    public void selectDepartureDate(String departureDate) {

        openDepartureCalendar();

        selectDate(departureDate);
    }

    public void selectReturnDate(String returnDate) {

        openReturnCalendar();

        selectDate(returnDate);
    }

    /**
     * Generic Date Selection
     */
    public void selectDate(String excelDate) {

        navigateToRequiredMonth(excelDate);

        String title = getCalendarTitle(excelDate);

        driver.findElement(By.xpath("//a[@title='" + title + "']")).click();
    }

    /**
     * Navigate to required month
     */
    private void navigateToRequiredMonth(String excelDate) {

        YearMonth targetMonth = getTargetMonth(excelDate);

        while (true) {

            YearMonth current = convertToYearMonth(getCurrentMonth());

            YearMonth next = convertToYearMonth(getNextDisplayedMonth());

            // Date month is already visible
            if (targetMonth.equals(current) || targetMonth.equals(next)) {
                break;
            }

            if (targetMonth.isAfter(next)) {

                clickNextMonth();

            } else {

                clickPreviousMonth();
            }
        }
    }

    /**
     * Convert Excel Date to YearMonth
     */
    private YearMonth getTargetMonth(String excelDate) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MMM-yyyy");

        LocalDate date = LocalDate.parse(excelDate, formatter);

        return YearMonth.from(date);
    }

    /**
     * Convert displayed month to YearMonth
     * Example :
     * July 2026
     */
    private YearMonth convertToYearMonth(String month) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);

        return YearMonth.parse(month, formatter);
    }

    /**
     * Convert Excel Date
     *
     * Excel :
     * 18-Jul-2026
     *
     * Calendar Title :
     * Select Saturday, Jul 18
     */
    private String getCalendarTitle(String excelDate) {

        DateTimeFormatter input =
                DateTimeFormatter.ofPattern("dd-MMM-yyyy");

        LocalDate date =
                LocalDate.parse(excelDate, input);

        DateTimeFormatter output =
                DateTimeFormatter.ofPattern("EEEE, MMM d", Locale.ENGLISH);

        return "Select " + date.format(output);
    }

    /**
     * Verify date is available
     */
    public boolean isDateDisplayed(String excelDate) {

        String title = getCalendarTitle(excelDate);

        return driver.findElements(
                By.xpath("//a[@title='" + title + "']")).size() > 0;
    }
}