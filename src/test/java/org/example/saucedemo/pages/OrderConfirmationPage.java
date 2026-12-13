package org.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderConfirmationPage extends BasePage {
    private static final By CONFIRMATION = By.className("complete-header");

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public String confirmationMessage() {
        return textOf(CONFIRMATION);
    }
}
