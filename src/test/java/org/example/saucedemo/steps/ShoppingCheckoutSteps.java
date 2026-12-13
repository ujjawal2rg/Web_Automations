package org.example.saucedemo.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.example.saucedemo.pages.CartPage;
import org.example.saucedemo.pages.CheckoutInformationPage;
import org.example.saucedemo.pages.CheckoutOverviewPage;
import org.example.saucedemo.pages.InventoryPage;
import org.example.saucedemo.pages.LoginPage;
import org.example.saucedemo.pages.OrderConfirmationPage;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;

public class ShoppingCheckoutSteps {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutInformationPage checkoutInformationPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private OrderConfirmationPage orderConfirmationPage;

    @Before
    public void initializePages() {
        WebDriver driver = Serenity.getDriver();
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutInformationPage = new CheckoutInformationPage(driver);
        checkoutOverviewPage = new CheckoutOverviewPage(driver);
        orderConfirmationPage = new OrderConfirmationPage(driver);
    }

    @Given("the customer opens the SauceDemo website")
    public void customerOpensSauceDemo() {
        loginPage.open();
    }

    @When("the customer logs in with username {string} and password {string}")
    public void customerLogsIn(String username, String password) {
        loginPage.loginAs(username, password);
        assertTrue(inventoryPage.isDisplayed(), "The inventory page should be displayed after login");
    }

    @When("adds {string} and {string} to the cart")
    public void addsProductsToCart(String firstProduct, String secondProduct) {
        inventoryPage.addProduct(firstProduct);
        inventoryPage.addProduct(secondProduct);
        inventoryPage.openCart();
    }

    @Then("the cart contains {string} and {string}")
    public void cartContainsProducts(String firstProduct, String secondProduct) {
        List<String> productsInCart = cartPage.productNames();
        assertEquals(List.of(firstProduct, secondProduct), productsInCart);
    }

    @When("the customer checks out with first name {string}, last name {string}, and postal code {string}")
    public void customerChecksOut(String firstName, String lastName, String postalCode) {
        cartPage.checkout();
        checkoutInformationPage.enterInformation(firstName, lastName, postalCode);
        checkoutOverviewPage.finishOrder();
    }

    @Then("the order confirmation message is {string}")
    public void orderConfirmationIs(String expectedMessage) {
        assertEquals(expectedMessage, orderConfirmationPage.confirmationMessage());
    }
}
