package com.cucumber.stepdefinitions;

import com.cucumber.pageobjects.CommonMethods;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.junit.Assert;

public class AmazonStepDefinitions {

    private final CommonMethods common;
    private String capturedProductName;
    private int capturedProductPrice;

    public AmazonStepDefinitions() {
        common = new CommonMethods();
    }

    @Given("user launches the Amazon application")
    public void user_launches_the_amazon_application() {
        common.launchApplication();
    }

    @When("user searches for {string}")
    public void user_searches_for(String product) {
        common.searchProduct(product);
    }

    @When("user searches for new product {string}")
    public void user_searches_for_new_product(String mobile) {
        common.searchnewProduct(mobile);
    }

    @Then("search results should be displayed")
    public void search_results_should_be_displayed() {
        Assert.assertTrue(common.isSearchResultDisplayed());
    }

    @Given("user is on the product listing page")
    public void user_is_on_the_product_listing_page() {
        // Already on listing page
    }






    @When("user selects the {int}(?:st|nd|rd|th)? item from the list")
    public void user_selects_the_item_from_the_list(int itemNumber) {
        common.selectNthItem(itemNumber);
        capturedProductName = common.getProductName();
        capturedProductPrice = common.getProductPriceAsInt();
    }

    @When("user adds the 5th product to the cart")
    public void user_adds_5th_product_to_the_cart() {
        common.addNthProductToCart(5);  // Always 5th product
    }

    @When("user adds the {int} product to cart")
    public void user_adds_the_nth_product_to_cart(int productNumber) {
        common.add1stProductToCart(productNumber);


    }

    @And("user click on add to cart btn on PDP page and go to checkout page")
    public void user_click_on_add_to_cart_btn_on_pdp_page() throws InterruptedException {
        common.addToCartFromPDP();
    }


    @And("user adds the selected item to the cart")
    public void user_adds_the_selected_item_to_the_cart() {
        common.addToCart();
    }

    @When("user navigates to the checkout page")
    public void user_navigates_to_the_checkout_page() throws InterruptedException {
        common.goToCheckout();
    }

    @When("customer clicks on cart icon")
    public void customer_clicks_on_cart_icon() {
        common.clickCartIconBtn();
    }


    @Then("selected item's amount should match the price captured from product listing")
    public void selected_item_amount_should_match_price() {
        int cartPrice = common.getCartPriceAsInt();
        Assert.assertEquals(capturedProductPrice, cartPrice);
    }

    @When("user deletes the item from the checkout page")
    public void user_deletes_the_item_from_the_checkout_page() throws InterruptedException {
        common.deleteItemFromCart();
    }

    @Then("the product should be removed successfully from the checkout")
    public void the_product_should_be_removed_successfully_from_the_checkout() {
        // Assert.assertTrue(common.isCartEmpty());
        common. assertProductRemovedFromCart();

    }

    @And("the user navigated to homepage successfully")
    public void the_user_navigated_to_homepage_successfully() {

        common.ClickOnAmazonIcon();
        // Assert.assertTrue(common.isUserOnHomePage());
    }

    @When("user selects the {int} item from the list")
    public void userSelectsTheItemFromTheList(int itemNumber) {
        common.selectNthItem(itemNumber);



    }


    @When("user clicks on pagination {int}")
    public void user_clicks_on_pagination(int pageNumber) {
        common.clickOnPagination(pageNumber);
    }



    @And("user need to click on checkoutpage")
    public void userNeedToClickOnCheckoutpage() {
        common.clickProceedToCheckout();
    }
}