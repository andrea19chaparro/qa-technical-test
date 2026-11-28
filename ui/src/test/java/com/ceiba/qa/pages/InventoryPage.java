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

    // Localizadores
    private By sortDropdown = By.className("product_sort_container");
    private By priceInventory = By.className("inventory_item_price");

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
                ExpectedConditions.visibilityOfAllElementsLocatedBy(priceInventory)
        );
        List<Double> prices = new java.util.ArrayList<>();
        for (WebElement element : priceElements) {
            prices.add(Double.parseDouble(element.getText().replace("$", "").trim()));
        }
        return prices;
    }

}
