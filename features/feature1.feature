Feature: amazon

  @first
  Scenario: Adding product to cart
    Given user is on amazon homepage
    When user searches for "iphone_18"
    Then list of products should be displayed
    And user selects the first product from the list
    And user add the product to cart
    Then user verifies that the product is added to cart successfully
