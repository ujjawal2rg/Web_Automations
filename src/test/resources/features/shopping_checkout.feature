@E2E_Test
Feature: SauceDemo shopping checkout
  As a customer
  I want to buy products from SauceDemo
  So that I can complete an online order

  Scenario: Complete checkout for two products
    Given the customer opens the SauceDemo website
    When the customer logs in with username "standard_user" and password "secret_sauce"
    And adds "Sauce Labs Backpack" and "Sauce Labs Bike Light" to the cart
    Then the cart contains "Sauce Labs Backpack" and "Sauce Labs Bike Light"
    When the customer checks out with first name "Ada", last name "Lovelace", and postal code "90210"
    Then the order confirmation message is "Thank you for your order!"
