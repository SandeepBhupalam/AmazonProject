package com.cucumber.pageobjects;

import org.openqa.selenium.By;

public final class AmazonLocators {

    private AmazonLocators() {}

//    // Home Page
//    public static final By SEARCH_BOX = By.id("twotabsearchtextbox");
//    public static final By SEARCH_BUTTON = By.cssSelector("div.nav-search-submit input[type='submit']");
//    public static final By AMAZON_LOGO = By.id("nav-logo-sprites");
//
//    // Search Results
//    public static final By PRODUCT_TITLES = By.xpath("//h2[contains(@class,'a-size-medium a-text-normal')]");
//    public static final By PRODUCT_PRICES = By.xpath("//span[@class='a-price-whole']");
//    public static final By NEXT_PAGE = By.xpath("//a[contains(@class,'s-pagination-next')]");
//    public static final By PAGE_NUMBER = By.xpath("//span[contains(@class,'s-pagination-item s-pagination-selected')]");
//
//    // Product Detail Page
//    public static final By PRODUCT_TITLE = By.id("productTitle");
//    public static final By PRODUCT_PRICE = By.xpath("//span[@class='a-price-whole']");
//    public static final By ADD_TO_CART_BUTTON = By.id("add-to-cart-button");
//
//    // Cart Page
//    public static final By CART_ICON = By.id("nav-cart");
//    public static final By CART_PRODUCT_TITLE = By.xpath("//span[@class='a-truncate-cut']");
//    public static final By CART_PRODUCT_PRICE = By.xpath("//span[@class='sc-product-price']");
//    public static final By DELETE_ITEM = By.xpath("//input[@value='Delete']");
//    public static final By PROCEED_TO_CHECKOUT = By.name("proceedToRetailCheckout");
//
//    // Checkout Page
//    public static final By CHECKOUT_PRODUCT_TITLE = By.xpath("//span[@class='a-truncate-cut']");
//    public static final By CHECKOUT_TOTAL_PRICE = By.xpath("//span[@id='sc-subtotal-amount-activecart']//span");
//    public static final By EMPTY_CART_MESSAGE = By.xpath("//h1[contains(text(),'Your Amazon Cart is empty')]");

    public static By SEARCH_BOX = By.id("twotabsearchtextbox");
    public static By SEARCH_BUTTON = By.id("nav-search-submit-button");
    public static By PRODUCT_TITLES = By.xpath("//a[@class='a-link-normal s-line-clamp-2 s-line-clamp-3-for-col-12 s-link-style a-text-normal']");
    public static By PRODUCT_TITLE = By.id("productTitle");
    public static By PRODUCT_PRICE = By.cssSelector("span.a-price-whole");
    public static By ADD_TO_CART_BUTTON = By.id("a-autoid-4-announce");
    public static By CART_ICON = By.cssSelector("div[id=nav-cart-count-container]");
    public static By PROCEED_TO_CHECKOUT = By.cssSelector("input[name=proceedToRetailCheckout]");
    public static By CHECKOUT_TOTAL_PRICE = By.cssSelector("span.a-price-whole");
    public static By DELETE_ITEM = By.xpath("//span[@data-a-selector='decrement-icon' and @class='a-icon a-icon-small-trash']");
    public static By EMPTY_CART_MESSAGE = By.xpath("//h1[contains(text(),'Your Amazon Cart is empty')]");






}