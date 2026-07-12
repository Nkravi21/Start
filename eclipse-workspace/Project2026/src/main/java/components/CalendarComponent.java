package components;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Base.BasePage;
import actions.ElementActions;
import actions.WaitActions;


public class CalendarComponent extends BasePage {

    private final ElementActions elementActions;
    private final WaitActions waitActions;

    public CalendarComponent(WebDriver driver) {
        super(driver);

        elementActions = new ElementActions(driver);
        waitActions = new WaitActions(driver);
    }

    // Locators
    private final By nextMonthButton =
            By.xpath("//span[@aria-label='Next Month']");

    private final By currentMonth =
            By.xpath("(//div[contains(@class,'DayPicker-Caption')])[1]");

    /**
     * Select Departure Date
     */
    public void selectDepartureDate(String date) {

        selectDate(date);

    }

    /**
     * Select Return Date
     */
    public void selectReturnDate(String date) {

        selectDate(date);

    }

    /**
     * Generic Date Selection
     */
    private void selectDate(String date) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MMM-yyyy");

        LocalDate targetDate =
                LocalDate.parse(date, formatter);

        String month =
                targetDate.getMonth().name().substring(0,1)
                + targetDate.getMonth().name().substring(1).toLowerCase();

        int year = targetDate.getYear();

        int day = targetDate.getDayOfMonth();

        while (true) {

            String displayedMonth =
                    elementActions.getText(currentMonth);

            if (displayedMonth.contains(month)
                    && displayedMonth.contains(String.valueOf(year))) {

                break;
            }

            elementActions.click(nextMonthButton);

        }

        By dayLocator = By.xpath("//p[text()='" + day + "']");

        elementActions.click(dayLocator);

    }

}