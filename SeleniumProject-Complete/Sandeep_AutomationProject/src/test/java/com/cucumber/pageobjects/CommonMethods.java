package com.cucumber.pageobjects;

import com.cucumber.base.BaseTest;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static java.lang.Thread.sleep;

public class CommonMethods {

    WebDriver driver;
    public WebDriverWait wait;
    public CommonMethods() {
        this.driver = BaseTest.getDriver();
    }

    public void launchApplication() {
        String url = BaseTest.getProperty("url");  // MUST match config.properties key
        System.out.println("Launching URL: " + url);
        if (url == null || url.isEmpty()) {
            throw new RuntimeException("URL not defined in config.properties");
        }
        driver.get(url);
    }

    public void searchProduct(String productName) {
        driver.findElement(AmazonLocators.SEARCH_BOX).sendKeys(productName);
        driver.findElement(AmazonLocators.SEARCH_BUTTON).click();
    }

    public boolean isSearchResultDisplayed() {
        return !driver.findElements(AmazonLocators.PRODUCT_TITLES).isEmpty();
    }

    public void selectNthItem(int n) {
        List<WebElement> products = driver.findElements(AmazonLocators.PRODUCT_TITLES);

        products.get(n - 1).click();
    }

    public String getProductName() {
        return driver.findElement(AmazonLocators.PRODUCT_TITLE).getText();
    }

    public int getProductPriceAsInt() {
        String priceText = driver.findElement(AmazonLocators.PRODUCT_PRICE).getText().replaceAll("[^0-9]", "");
        return Integer.parseInt(priceText);
    }

    public void addToCart() {
        driver.findElement(AmazonLocators.ADD_TO_CART_BUTTON).click();
    }

    public void clickCartIconBtn() {
        scrollToTop();
        driver.findElement(AmazonLocators.CART_ICON).click();
    }

    public void goToCheckout() throws InterruptedException {
        sleep(3000);
        driver.findElement(AmazonLocators.PROCEED_TO_CHECKOUT).click();
    }

    public int getCartPriceAsInt() {
        String priceText = driver.findElement(AmazonLocators.CHECKOUT_TOTAL_PRICE).getText().replaceAll("[^0-9]", "");
        return Integer.parseInt(priceText);
    }

    public void deleteItemFromCart() throws InterruptedException {

        sleep(5000);
        driver.findElement(AmazonLocators.DELETE_ITEM).click();
    }

    public boolean isCheckoutPageDisplayed() {
        return !driver.findElements(AmazonLocators.CHECKOUT_TOTAL_PRICE).isEmpty();
    }

    public boolean isCartEmpty() {
        return !driver.findElements(AmazonLocators.EMPTY_CART_MESSAGE).isEmpty();
    }

    public boolean isUserOnHomePage() {
        return driver.getCurrentUrl().equals(BaseTest.getProperty("url"));
    }


    public void addNthProductToCart(int n) {
        List<WebElement> products = driver.findElements(AmazonLocators.PRODUCT_TITLES);

        if (n > products.size()) throw new IllegalArgumentException("Not enough products in the list!");

        WebElement product = products.get(n - 1);

        driver.findElement(AmazonLocators.ADD_TO_CART_BUTTON).click();


    }


    public void addToCartFromPDP() throws InterruptedException {

        WebElement addToCartButton = driver.findElement(AmazonLocators.ADD_TO_CART_BUTTON);

        // Scroll the element into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCartButton);

        // Optionally, wait for the button to be clickable after scrolling
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
    }

    public void add1stProductToCart(int n) {
        List<WebElement> products = driver.findElements(AmazonLocators.PRODUCT_TITLES);

        if (products.size() < n) {
            throw new RuntimeException("Only " + products.size() + " products found, cannot select " + n);
        }

        // Click nth product
        products.get(n - 1).click();

        // Switch to new tab (Amazon opens product in new tab)
        for (String window : driver.getWindowHandles()) {
            driver.switchTo().window(window);
        }


    }

    public void scrollToTop() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo({top: 0, behavior: 'smooth'});");
    }

    public void scrollDown() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 1000);");
    }


    public void assertProductRemovedFromCart() {
        // Locate the removal message
        WebElement removedMessage = driver.findElement(By.xpath("//div[@class='sc-list-item-removed-msg']"));

        // Get the text and trim extra spaces
        String actualText = removedMessage.getText().trim();

        // Partial text we want to assert
        String expectedText = "was removed from Shopping Cart";

        // Assertion
        Assert.assertTrue("Expected message to contain: " + expectedText + " but was: " + actualText,
                actualText.contains(expectedText));
    }


    public void ClickOnAmazonIcon(){
        driver.findElement(By.cssSelector("a[class='nav-logo-link nav-progressive-attribute']")).click();
    }






    public void clickOnPagination(int pageNumber) {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Scroll down to pagination section
        js.executeScript("window.scrollBy(0,1200)");

        By pageLocator = By.xpath(
                "//a[contains(@class,'s-pagination-item') and text()='" + pageNumber + "']"
        );

        WebElement page = wait.until(
                ExpectedConditions.elementToBeClickable(pageLocator)
        );

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", page);
        js.executeScript("arguments[0].click();", page);
    }








    public void searchnewProduct(String productName) {
        driver.findElement(AmazonLocators.SEARCH_BOX).sendKeys(productName); // Amazon search box
        driver.findElement((AmazonLocators.SEARCH_BUTTON)).click();
        scrollDown();


    }

    public void clickProceedToCheckout() {


        // Amazon "Proceed to Buy" button
        By checkoutBtn = By.name("proceedToRetailCheckout");

        WebElement proceedButton = wait.until(
                ExpectedConditions.elementToBeClickable(checkoutBtn)
        );

        // Scroll to button
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", proceedButton);

        // Safe JS click (Amazon blocks normal click sometimes)
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", proceedButton);


    }













}



