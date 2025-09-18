package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WebDriverManager;

import static utils.Constants.DRIVER_EXPLICIT_WAIT;

public class BasePage {

    protected static WebDriver driver;
    protected static WebDriverWait wait;

    public BasePage() {}

    public BasePage(WebDriverManager webDriverManager) {
        driver = webDriverManager.getDriver();
        wait = webDriverManager.getWait(DRIVER_EXPLICIT_WAIT);
    }

    protected static WebElement waitForElementToBeDisplayed(By locator) {
        return wait.until(ExpectedConditions.visibilityOf(findElement(locator)));
    }

    protected static String getWebElementText(By locator) {
        return findElement(locator).getText();
    }

    protected static void clickElement(By locator) {
        findElement(locator).click();
    }

    protected static WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    protected static WebElement insertText(By locator, String text) {
        WebElement element = waitForElementToBeDisplayed(locator);
        element.sendKeys(text);
        return element;
    }

    protected static WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected static WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
