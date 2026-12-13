package org.example.saucedemo.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {
    private static final By CART_ITEMS = By.cssSelector(".cart_item .inventory_item_name");
    private static final By CHECKOUT_BUTTON = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> productNames() {
        return driver.findElements(CART_ITEMS).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void checkout() {
        click(CHECKOUT_BUTTON);
    }
}
