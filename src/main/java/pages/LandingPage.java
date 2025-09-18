package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import static utils.Constants.*;

public class LandingPage extends CommonPage {

    private static LandingPage landingPage;

    private By homePageContainer = By.className("page-home");

    private LandingPage() {}

    public static LandingPage getInstance() {
        if (landingPage == null) {
            landingPage = new LandingPage();
        }
        return landingPage;
    }

    public boolean isHomePageDisplayed() {
        return waitForElementToBeDisplayed(homePageContainer).isDisplayed();
    }

    public void selectService(String service) {
        String toSelect = switch (service.toLowerCase()) {
            case "hotels" -> HOTELS;
            case "cars" -> CARS;
            case "flights" -> FLIGHTS;
            case "bundles" -> BUNDLES;
            default -> throw new IllegalArgumentException("Service is not supported: " + service);
        };
        WebElement serviceTab = waitForElementToBeDisplayed(By.xpath("//div[@class = 'farefinder-options']/div[@data-bdd = 'farefinder-option-" + toSelect.toLowerCase() + "']/div"));
        // Need to double-click element in order to register action
        new Actions(driver)
                .moveToElement(serviceTab)
                .doubleClick()
                .perform();
    }

    public boolean isExpectedSubmitButtonDisplayed(String service) {
        String buttonText = switch (service.toLowerCase()) {
            case "hotels" -> HOTEL;
            case "cars" -> CAR;
            case "flights" -> FLIGHT;
            case "bundles" -> BUNDLE;
            default -> throw new IllegalArgumentException("Service is not supported: " + service);
        };
        if (findElement(By.xpath("//button/span[contains(text(), 'Find a')] ")).getText().equals("Find a " + buttonText)) {
            WebElement submitButton = waitForElementToBeDisplayed(By.xpath("//button[@type = 'submit' and span/text() = 'Find a " + buttonText + "']"));
            return submitButton.isEnabled();
        } else return false;
    }
}
