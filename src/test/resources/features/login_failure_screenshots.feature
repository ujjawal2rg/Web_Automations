@intentional-failures
Feature: Serenity screenshots for failed login assertions
  The assertions in these examples intentionally expect incorrect messages
  so that failed scenarios appear in the Serenity report with screenshots.

  Scenario: Capture a screenshot when the locked-user message assertion fails
    Given the customer opens SauceDemo for a failure screenshot example
    When the customer submits username "locked_out_user" and password "secret_sauce"
    Then the login error message is "The account is locked"

  Scenario: Capture a screenshot when the invalid-credentials message assertion fails
    Given the customer opens SauceDemo for a failure screenshot example
    When the customer submits username "not_a_user" and password "wrong_password"
    Then the login error message is "Invalid credentials"
