package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class WebDriverHelper {

    public static WebDriver driver;

    public WebDriverHelper(WebDriver driver) {
        this.driver = driver;
    }

    public enum Conditions {
        VISIBLE,
        CLICKABLE,
        PRESENT
    }

    public static WebElement FluentWait(By locator, int timeoutInSeconds, int pollingIntervals,
            Conditions conditionType) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutInSeconds))
                .pollingEvery(Duration.ofSeconds(pollingIntervals))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementNotInteractableException.class);

        try {
            switch (conditionType) {
                case VISIBLE:
                    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                case CLICKABLE:
                    return wait.until(ExpectedConditions.elementToBeClickable(locator));
                case PRESENT:
                    return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                default:
                    throw new IllegalArgumentException("Invalid condition type: " + conditionType);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    public void sendKeys(By locator, String value) {
        FluentWait(locator, 300, 5, Conditions.VISIBLE);
        FluentWait(locator, 300, 5, Conditions.CLICKABLE);
        try {
            driver.findElement(locator).sendKeys(value);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void click(By locator) {
        FluentWait(locator, 300, 5, Conditions.VISIBLE);
        FluentWait(locator, 300, 5, Conditions.CLICKABLE);
        try {
            driver.findElement(locator).click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", driver.findElement(locator));
        }
    }

    public void enterAction(By locator) {
        FluentWait(locator, 300, 5, Conditions.VISIBLE);
        driver.findElement(locator).sendKeys(Keys.ENTER);
    }

    public void switchWindow() {
        String currWindow = driver.getWindowHandle();
        System.out.println(driver.getTitle());
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(currWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
        System.out.println(driver.getTitle());
    }

    public void scrollToElement(By locator) {
        FluentWait(locator, 300, 5, Conditions.VISIBLE);
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public String getTitle() {
        return driver.getTitle();
    }

}
