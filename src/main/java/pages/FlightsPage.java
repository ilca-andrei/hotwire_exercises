package pages;

import org.openqa.selenium.By;

public class FlightsPage extends CommonPage {

    private static FlightsPage flightsPage;

    private By selectedStartDate = By.xpath("//input[@id = 'input1-farefinder-flight-date']");
    private By selectedEndDate = By.xpath("//input[@id = 'input2-farefinder-flight-date']");
    private By passengersPicker = By.xpath("//div[@data-bdd = 'farefinder-occupant-selector-flight-input']");
    private By selectedPassengers = By.xpath("//input[@id = 'farefinder-occupant-selector-flight-input']");
    private By increaseAdultCountButton = By.xpath("//button[@data-bdd = 'farefinder-occupant-selector-flight-adults-button-increase']");
    private By increaseChildrenCountButton = By.xpath("//button[@data-bdd = 'farefinder-occupant-selector-flight-children-button-increase']");
    private By passengerDoneButton = By.xpath("//button[@data-bdd = 'farefinder-flight-donebutton-passengers']");
    private By flyFromField = By.xpath("//input[@data-bdd = 'farefinder-flight-origin-input']");
    private By flyToField = By.xpath("//input[@data-bdd = 'farefinder-flight-destination-input']");

    private FlightsPage() {}

    public static FlightsPage getInstance() {
        if (flightsPage == null) {
            flightsPage = new FlightsPage();
        }
        return flightsPage;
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

    public void selectPassengers(int adult, int children) {
        findElement(passengersPicker).click();
        // Default selection for Adults in the app is 1 adult
        for (int i = 1; i < adult; i++) {
            waitForElementToBeDisplayed(increaseAdultCountButton).click();
        }

        for (int i = 0; i < children; i++) {
            waitForElementToBeDisplayed(increaseChildrenCountButton).click();
        }
        waitForElementToBeDisplayed(passengerDoneButton).click();
    }

    public String getDisplayedPassengersValue() {
        return findElement(selectedPassengers).getAttribute("value");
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
}
