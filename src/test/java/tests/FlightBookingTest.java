package tests;

import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static utils.Constants.*;
import static utils.DateUtils.getOffsetDate;

public class FlightBookingTest extends BaseTest {

    @Test
    public void selectFlightServices() {

        // Verify Home page is displayed
        logger.info("Verifying Home page container is displayed.");
        assertTrue(landingPage.isHomePageDisplayed());

        // Select service
        logger.info("Selecting service.");
        landingPage.selectService(FLIGHTS);
        assertTrue(landingPage.isExpectedSubmitButtonDisplayed(FLIGHTS));

        // Insert From and To airports
        logger.info("Inserting From and To airport locations");
        flightsPage.insertFlightFromAndToLocations("LAX", "Otopeni");
        // Verify airports selection is correct
        logger.info("Verifying selected airports values.");
        assertTrue(flightsPage.getSelectedAirportLocation(FROM).contains("Los Angeles"), "Selected departure airport does not match expected.");
        assertTrue(flightsPage.getSelectedAirportLocation(TO).contains("Otopeni"), "Selected arrival airport does not match expected.");

        // Select departing and returning dates
        logger.info("Selecting departing and returning dates.");
        flightsPage.selectDepartingAndReturningDates(7, 14);
        // Verify displayed dates match the dates selected from the date picker table
        logger.info("Verifying Departing date is correct.");
        assertEquals(getOffsetDate(7), flightsPage.getSelectedFlightDate(FROM), "Actual departing date does not match expected date.");
        logger.info("Verifying Returning date is correct.");
        assertEquals(getOffsetDate(14), flightsPage.getSelectedFlightDate(TO), "Actual returning date does not match expected date.");

        // Select passengers
        logger.info("Selecting passengers");
        flightsPage.selectPassengers(2, 0);
        //Verify displayed passengers type and count is correct
        assertEquals(flightsPage.getDisplayedPassengersValue(), flightsPage.expectedPassengersValue(2, 0, 0), "Passengers count does not match expected.");
    }

    @Test
    public void selectBundlesServices() {

        // Verify Home page is displayed
        logger.info("Verifying Home page container is displayed.");
        assertTrue(landingPage.isHomePageDisplayed());

        // Select service
        logger.info("Selecting service.");
        landingPage.selectService(BUNDLES);
        assertTrue(landingPage.isExpectedSubmitButtonDisplayed(BUNDLES));

        // Select bundles option
        logger.info("Selecting bundles options.");
        List<String> selectBundleOptions = Arrays.asList(FLIGHT, HOTEL, CAR);
        bundlesPage.selectBundleOption(selectBundleOptions);
        // Verify selected bundles options
        logger.info("Verifying the selected bundles options match expected.");
        assertEquals(selectBundleOptions, bundlesPage.getSelectedBundleOption(selectBundleOptions), "Selected bundles options do not match the expected ones.");

        // Insert From and To airports
        logger.info("Inserting From and To airport locations.");
        bundlesPage.insertFlightFromAndToLocations("Madrid MAD", "Cluj-Napoca");
        // Verify airports selection is correct
        logger.info("Verifying selected airports values.");
        assertTrue(bundlesPage.getSelectedAirportLocation(FROM).contains("Madrid"), "Selected departure airport does not match expected.");
        assertTrue(bundlesPage.getSelectedAirportLocation(TO).contains("Cluj-Napoca"), "Selected arrival airport does not match expected.");

        // Select car pickup and drop off options
        logger.info("Selecting car pickup and drop off options.");
        bundlesPage.selectCarPickupAndDropOffOptions("Afternoon", "Morning");
        //Verify displayed values are correct
        assertEquals(bundlesPage.getSelectedCarPickupAndDropOffValues("pickup"), "Afternoon", "Actual car pickup valu does not match expected.");
        assertEquals(bundlesPage.getSelectedCarPickupAndDropOffValues("dropOff"), "Afternoon", "Actual car drop off valu does not match expected.");

        // Select departing and returning dates
        logger.info("Selecting departing and returning dates.");
        flightsPage.selectDepartingAndReturningDates(3, 11);
        // Verify displayed dates match the dates selected from the date picker table
        logger.info("Verifying Departing date is correct.");
        assertEquals(getOffsetDate(3), bundlesPage.getSelectedFlightDate(FROM), "Actual departing date does not match expected date.");
        logger.info("Verifying Returning date is correct.");
        assertEquals(getOffsetDate(11), bundlesPage.getSelectedFlightDate(TO), "Actual returning date does not match expected date.");

        // Select passengers
        logger.info("Selecting travelers");
        bundlesPage.selectTravelers(2, 1);
        bundlesPage.selectChildAge(4);
        //Verify displayed passengers type and count is correct
        assertEquals(bundlesPage.getDisplayedPassengersValue(), bundlesPage.expectedPassengersValue(2, 1, 1), "Passengers count does not match expected.");
    }
}
