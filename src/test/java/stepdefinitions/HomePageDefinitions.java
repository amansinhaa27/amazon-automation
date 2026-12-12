package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePageAction;

public class HomePageDefinitions {

    HomePageAction action = Hooks.action1;

    @Given("user is on amazon homepage")
    public void user_is_on_amazon_homepage() {
        action.verifyHomePage();

    }

    @When("user searches for {string}")
    public void user_searches_for(String productName) {
        action.searchProduct(productName);
    }

    @Then("list of products should be displayed")
    public void list_of_products_should_be_displayed() {
        action.verifyHomePage();
    }

    @Then("user selects the first product from the list")
    public void user_selects_the_first_product_from_the_list() {
        action.selectfirstProduct();
    }

    @Then("user add the product to cart")
    public void user_add_the_product_to_cart() {
        action.addToCart();
    }

    @Then("user verifies that the product is added to cart successfully")
    public void user_verifies_that_the_product_is_added_to_cart_successfully() {
        action.goToCart();
    }

}
