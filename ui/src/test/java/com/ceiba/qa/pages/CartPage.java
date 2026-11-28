package com.ceiba.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Localizadores carrito de compras
    private By cartLink = By.className("shopping_cart_link");

    //Localizadores de items dentro del carrito
    private By checkoutButton = By.id("checkout");
    private By cartItems = By.className("cart_item");
    private By cartItemPrice = By.className("inventory_item_price");
    private By removeButton = By.cssSelector("button.cart_button");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }

    public double removeMostExpensiveProductFromCart() {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cartItems));
        WebElement mostExpensiveItem = null;
        double maxPrice = Double.MIN_VALUE;

        for (WebElement item : items) {
            String priceText = item.findElement(cartItemPrice).getText().replace("$", "").trim();
            double price = Double.parseDouble(priceText);
            if (price > maxPrice) {
                maxPrice = price;
                mostExpensiveItem = item;
            }
        }
        if (mostExpensiveItem != null) {
            mostExpensiveItem.findElement(removeButton).click();
        }
        return maxPrice;
    }
}
