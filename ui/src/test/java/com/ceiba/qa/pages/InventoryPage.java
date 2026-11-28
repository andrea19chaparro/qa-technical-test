package com.ceiba.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Localizadores para productos y carrito
    private By sortDropdown = By.className("product_sort_container");
    private By inventoryItems = By.className("inventory_item");
    private By itemPrice = By.className("inventory_item_price");
    private By addToCartButton = By.cssSelector("button.btn_inventory");
    private By cartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void sortByVisibleText(String optionText) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        Select select = new Select(dropdown);
        select.selectByVisibleText(optionText);
    }

    public List<Double> getAllProductPrices() {
        List<WebElement> priceElements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(itemPrice)
        );
        List<Double> prices = new java.util.ArrayList<>();
        for (WebElement element : priceElements) {
            prices.add(Double.parseDouble(element.getText().replace("$", "").trim()));
        }
        return prices;
    }

    public double addCheapestProduct() {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        WebElement cheapestItem = null;
        double minPrice = Double.MAX_VALUE;

        for (WebElement item : items) {
            double price = parsePrice(item.findElement(itemPrice).getText());
            if (price < minPrice) {
                minPrice = price;
                cheapestItem = item;
            }
        }
        if (cheapestItem != null) {
            cheapestItem.findElement(addToCartButton).click();
        }
        return minPrice;
    }

    private double parsePrice(String priceText) {
        return Double.parseDouble(priceText.replace("$", "").trim());
    }

    public String getCartBadgeText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText().trim();
    }

    public double addMostExpensiveProduct() {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        WebElement mostExpensiveItem = null;
        double maxPrice = Double.MIN_VALUE;

        for (WebElement item : items) {
            double price = parsePrice(item.findElement(itemPrice).getText());
            if (price > maxPrice) {
                maxPrice = price;
                mostExpensiveItem = item;
            }
        }
        if (mostExpensiveItem != null) {
            mostExpensiveItem.findElement(addToCartButton).click();
        }
        return maxPrice;
    }

    public void addDifferentProducts(int quantity) {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(inventoryItems));
        int added = 0;
        for (WebElement item : items) {
            WebElement button = item.findElement(addToCartButton);
            if (button.getText().equalsIgnoreCase("Add to cart")) {
                button.click();
                added++;
                if (added == quantity) {
                    break;
                }
            }
        }
    }


}
