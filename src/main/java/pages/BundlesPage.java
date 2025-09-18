package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

import static utils.Constants.*;

public class BundlesPage extends CommonPage {

    private static BundlesPage bundlesPage;

    private By flightButton = By.xpath("//button[@data-bdd = 'farefinder-package-bundleoption-flight']");
    private By hotelButton = By.xpath("//button[@data-bdd = 'farefinder-package-bundleoption-hotel']");
    private By carButton = By.xpath("//button[@data-bdd = 'farefinder-package-bundleoption-car']");
    private By carPickUpInput = By.xpath("//select[@name = 'carPickupTime']");
    private By carDropOffInput = By.xpath("//select[@name = 'carDropoffTime']");
    private By travelersPicker = By.xpath("//div[@data-bdd = 'farefinder-occupant-selector-package-input']");
    private By increaseAdultCountButton = By.xpath("//button[@data-bdd = 'farefinder-occupant-selector-package-adults-button-increase']");
    private By increaseChildrenCountButton = By.xpath("//button[@data-bdd = 'farefinder-occupant-selector-package-children-button-increase']");
    private By travelersDoneButton = By.xpath("//button[@data-bdd = 'farefinder-package-donebutton-passengers']");
    private By childAgePicker = By.xpath("//select[contains(@data-bdd, 'farefinder-occupant-selector-package-children-ages')]");
    private By flyFromField = By.xpath("//input[@data-bdd = 'farefinder-package-origin-location-input']");
    private By flyToField = By.xpath("//input[@data-bdd = 'farefinder-package-destination-location-input']");
    private By selectedStartDate = By.xpath("//input[@id = 'input1-farefinder-package-date']");
    private By selectedEndDate = By.xpath("//input[@id = 'input2-farefinder-package-date']");
    private By selectedPassengers = By.xpath("//input[@id = 'farefinder-occupant-selector-package-input']");

    private BundlesPage() {}

    public static BundlesPage getInstance() {
        if (bundlesPage == null) {
            bundlesPage = new BundlesPage();
        }
        return bundlesPage;
    }

    public void selectBundleOption(List<String> bundleOptions) {
        for (String s : bundleOptions) {
            By toSelect = switch (s.toLowerCase()) {
                case HOTEL -> hotelButton;
                case FLIGHT -> flightButton;
                case CAR -> carButton;
                default -> throw new IllegalArgumentException("Service is not supported: " + bundleOptions);
            };
            WebElement option = findElement(toSelect);
            if (!option.getAttribute("class").contains("active")) {
                waitForClickable(option).click();
            }
        }
    }

    public List<String> getSelectedBundleOption(List<String> bundleOptionsToCheck) {
        List<String> selectedOptions = new ArrayList<String>();
        for (String s : bundleOptionsToCheck) {
            WebElement option = findElement(By.xpath("//button[@data-bdd = 'farefinder-package-bundleoption-" + s.toLowerCase() + "']"));
            if (option.getAttribute("class").contains("active")) {
                selectedOptions.add(s);
            }
        }
        return selectedOptions;
    }

    public void selectChildAge(int age) {
        waitForClickable(childAgePicker).click();
        waitForClickable(By.xpath("//select[@name = 'age']/option[@value = '" + age + "']")).click();
    }

    public void selectCarPickupAndDropOffOptions(String pickup, String dropOff) {
        openCarTimeDropdown(carPickUpInput);
        WebElement pickupSelection = findElement(By.xpath("//select[@name = 'carPickupTime']/option[@value = '" + pickup + "']"));
        waitForClickable(pickupSelection).click();

        openCarTimeDropdown(carDropOffInput);
        WebElement dropOffSelection = findElement(By.xpath("//select[@name = 'carDropoffTime']/option[@value = '" + dropOff + "']"));
        waitForClickable(dropOffSelection).click();
    }

    public String getSelectedCarPickupAndDropOffValues(String pickupOrDropOff) {
        String value = "";
        if (pickupOrDropOff.toLowerCase().equals("pickup")) {
            value = getWebElementText(carPickUpInput);
        } else if (pickupOrDropOff.toLowerCase().equals("dropOff")) {
            value = getWebElementText(carDropOffInput);
        }
        return value;
    }

    private void openCarTimeDropdown(By locator) {
        WebElement carInput = null;
        if (locator.equals(carPickUpInput)) {
            carInput = findElement(carPickUpInput);
        } else if (locator.equals(carDropOffInput)) {
            carInput = findElement(carDropOffInput);
        }
        waitForClickable(carInput).click();
    }

    public void selectTravelers(int adult, int children) {
        findElement(travelersPicker).click();
        // Default selection for Adults in the app is 2 adults
        for (int i = 2; i < adult; i++) {
            waitForElementToBeDisplayed(increaseAdultCountButton).click();
        }

        for (int i = 0; i < children; i++) {
            waitForElementToBeDisplayed(increaseChildrenCountButton).click();
        }
        waitForElementToBeDisplayed(travelersDoneButton).click();
    }

    public String getSelectedAirportLocation(String fromOrTo) {
        String airport = "";
        if (fromOrTo.equals("from")) {
            airport = findElement(flyFromField).getAttribute("value");
        } else if (fromOrTo.equals("to")) {
            airport = findElement(flyToField).getAttribute("value");
        }
        return airport;
    }

    public String getSelectedFlightDate(String fromOrTo) {
        String date = "";
        if (fromOrTo.equals("from")) {
            date = findElement(selectedStartDate).getAttribute("value");
        } else if (fromOrTo.equals("to")) {
            date = findElement(selectedEndDate).getAttribute("value");
        }
        return date;
    }

    public String getDisplayedPassengersValue() {
        return findElement(selectedPassengers).getAttribute("value");
    }
}
