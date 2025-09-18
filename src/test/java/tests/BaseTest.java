package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import pages.*;
import utils.WebDriverManager;

import java.util.logging.Level;
import java.util.logging.Logger;

import static utils.Constants.LANDING_PAGE_URL;
import static utils.WebDriverManager.getInstance;
import static utils.WebDriverManager.quitDriver;

public class BaseTest {

    protected static WebDriver driver;

    protected static Logger logger;

    protected static BasePage basePage;
    protected static CommonPage commonPage;
    protected static LandingPage landingPage;
    protected static FlightsPage flightsPage;
    protected static BundlesPage bundlesPage;

    @BeforeTest(alwaysRun = true)
    public void setUp() {
        logger = Logger.getLogger(BaseTest.class.getName());
        logger.setLevel(Level.INFO);
        logger.info("Staring test setup.");

        WebDriverManager webDriverManager = getInstance("chrome");
        driver = webDriverManager.getDriver();
        driver.manage().window().maximize();

        basePage = new BasePage(webDriverManager);
        commonPage = CommonPage.getInstance();
        landingPage = LandingPage.getInstance();
        flightsPage = FlightsPage.getInstance();
        bundlesPage = BundlesPage.getInstance();
    }

    @BeforeMethod(alwaysRun = true)
    public void navigateToLandingPage() {
        // Unstuck page continuous loading after first test
        driver.navigate().refresh();
        logger.info("Navigating to Landing page.");

        // Unstuck page continuous loading after reaching the landing page
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            driver.navigate().to(LANDING_PAGE_URL);
            Thread.sleep(5000);
            js.executeScript("return window.stop();");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterTest(alwaysRun = true)
    public void tearDown() {
        logger.info("Closing browser.");
        quitDriver();
    }
}
