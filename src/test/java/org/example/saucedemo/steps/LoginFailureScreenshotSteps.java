package org.example.saucedemo.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.saucedemo.pages.LoginPage;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;

public class LoginFailureScreenshotSteps {
    private LoginPage loginPage;

    @Before
    public void initializeLoginPage() {
        WebDriver driver = Serenity.getDriver();
        loginPage = new LoginPage(driver);
    }

    @Given("the customer opens SauceDemo for a failure screenshot example")
    public void openSauceDemoForFailureExample() {
        loginPage.open();
    }

    @When("the customer submits username {string} and password {string}")
    public void submitCredentials(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @Then("the login error message is {string}")
    public void loginErrorMessageIs(String expectedMessage) {
        assertEquals(expectedMessage, loginPage.errorMessage());
    }
}
