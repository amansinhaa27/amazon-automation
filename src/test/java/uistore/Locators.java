package uistore;

import org.openqa.selenium.By;

public class Locators {

    public static final By searchBox = By.id("twotabsearchtextbox");
    public static final By listItem = By.xpath(
            "//div[@data-cy=\"title-recipe\"]//a[@class='a-link-normal s-line-clamp-3 s-link-style a-text-normal']");
    public static final By addToCartButton = By.xpath("(//input[@id='add-to-cart-button'])[2]");
    public static final By cartButton = By
            .xpath("//div[@id='attach-cart-info-content']//input[@class='a-button-input']");

}
