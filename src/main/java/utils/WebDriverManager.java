package utils;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WebDriverManager {

    private static WebDriverManager instance;
    private static WebDriver driver;
    private static WebDriverWait wait;

    private WebDriverManager() {}

    public static WebDriverManager getInstance(String browser) {
        if(driver == null) {
            instance = new WebDriverManager();
            initializeDriver(browser);
        }
        return instance;
    }

    public WebDriverWait getWait(int seconds) {
        if (wait == null) {
            wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        }
        return wait;
    }

    private static void initializeDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.setPageLoadStrategy(PageLoadStrategy.NONE);
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            default:
                throw new RuntimeException("Browser " + browser + "is not supported.");
        }

    }

    public WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
