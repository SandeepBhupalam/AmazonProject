@Sandeep
Feature: Amazon E-Commerce Checkout Flow
  This feature validates search, product selection,
  checkout, pagination, and cart deletion flows on Amazon.

  Background:
    Given user launches the Amazon application

  @smoke @search
  Scenario Outline: Search for mobiles and verify search results
    When user searches for "<product>"
    Given user is on the product listing page
    When user adds the 5th product to the cart
    And customer clicks on cart icon
    When user deletes the item from the checkout page
    Then the product should be removed successfully from the checkout
    And the user navigated to homepage successfully
    When user searches for new product "<products>"
    When user clicks on pagination 2
    When user adds the 1 product to cart
    And user click on add to cart btn on PDP page and go to checkout page

    Examples:
      | product | products  |
      | acer tv | acer tv    |