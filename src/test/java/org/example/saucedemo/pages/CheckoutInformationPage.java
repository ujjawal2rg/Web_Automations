package org.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage extends BasePage {
    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE_BUTTON = By.id("continue");

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    public void enterInformation(String firstName, String lastName, String postalCode) {
        enterText(FIRST_NAME, firstName);
        enterText(LAST_NAME, lastName);
        enterText(POSTAL_CODE, postalCode);
        click(CONTINUE_BUTTON);
    }
}
