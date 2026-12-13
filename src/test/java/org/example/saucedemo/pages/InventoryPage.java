package org.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    private static final By TITLE = By.className("title");
    private static final By CART_LINK = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return isVisible(TITLE) && "Products".equals(textOf(TITLE));
    }

    public void addProduct(String productName) {
        By addButton = By.xpath(
                "//div[@data-test='inventory-item'][.//*[@data-test='inventory-item-name' and normalize-space()=\""
                        + productName + "\"]]//button"
        );
        click(addButton);
    }

    public void openCart() {
        click(CART_LINK);
    }
}
