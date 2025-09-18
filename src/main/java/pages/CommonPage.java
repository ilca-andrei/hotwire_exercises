package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.time.LocalDate;

public class CommonPage extends BasePage {

    private static CommonPage commonPage;

    private By locationDropDown = By.xpath("//ul[@class = 'dropdown-menu large']");
    private By startDatePicker = By.xpath("//div[contains(@data-bdd, 'startdate-input')]");
    private By endDatePicker = By.xpath("//div[contains(@data-bdd, 'enddate-input')]");

    public CommonPage() {}

    public static CommonPage getInstance() {
        if (commonPage != null) {
            commonPage = new CommonPage();
        }
        return commonPage;
    }

    private void insertFlyLocation(String direction, String location) {
        By flightDestinationInput = By.xpath("//label[text() = 'Fly " + direction + "']/following-sibling::div/input");
        WebElement field = insertText(flightDestinationInput, location);
        waitForClickable(locationDropDown);
        field.sendKeys(Keys.ENTER);
    }

    public void insertFlightFromAndToLocations(String fromLocation, String toLocation) {
        insertFlyLocation("from", fromLocation);
        insertFlyLocation("to", toLocation);
    }

    public void selectDepartingAndReturningDates(int departOffset, int returnOffset) {
        selectDate(startDatePicker, departOffset);
        selectDate(endDatePicker, returnOffset);
    }

    private void selectDate(By locator, int offset) {
        LocalDate localDate = LocalDate.now().plusDays(offset);
        String month = localDate.getMonth().toString();
        String year = String.valueOf(localDate.getYear());
        String day = String.valueOf(localDate.getDayOfMonth());

        String formattedMonth = month.charAt(0) + month.substring(1).toLowerCase();

        clickElement(locator);
        WebElement dateToPick = findElement(By.xpath("//td[@aria-label = '" + formattedMonth + " " + day + ", " + year + "']"));
        dateToPick.click();
    }

    public String expectedPassengersValue(int adults, int children, int room) {
        StringBuilder expected = new StringBuilder();

        if (room > 1) {
            expected.append(room).append(" Rooms, ");
        } else if (room == 1) {
            expected.append(room).append( " Room, ");
        }

        if (adults != 1) {
            expected.append(adults).append(" Adults, ");
        } else expected.append(adults).append(" Adult, ");

        if (children != 1) {
            expected.append(children).append(" Children");
        } else expected.append(children).append(" Child");
        return expected.toString();
    }
}
