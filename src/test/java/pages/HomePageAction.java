package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import com.aventstack.extentreports.ExtentTest;

import uistore.Locators;
import utils.WebDriverHelper;

public class HomePageAction {
    ExtentTest test;
    WebDriverHelper helper;

    public HomePageAction(WebDriver driver, ExtentTest test) {
        helper = new WebDriverHelper(driver);
        this.test = test;
    }

    public void verifyHomePage() {
        String title = helper.getTitle();
        if (title.contains("Amazon")) {
            test.pass("User is on Amazon homepage");
        } else {
            test.fail("User is not on Amazon homepage");
        }
    }

    public void searchProduct(String productName) {
        helper.sendKeys(Locators.searchBox, productName);
        helper.enterAction(Locators.searchBox);
    }

    public void selectfirstProduct() {
        helper.click(Locators.listItem);
    }

    public void addToCart() {
        helper.switchWindow();
        helper.scrollToElement(Locators.addToCartButton);
        helper.click(Locators.addToCartButton);
    }

    public void goToCart() {
        helper.click(Locators.cartButton);
    }

    public void verifyProductPage() {
        String title = helper.getTitle();
        if (title.contains("iphone")) {
            test.pass("User is on Product page");
        } else {
            test.fail("User is not on Product page");
        }
    }

}
