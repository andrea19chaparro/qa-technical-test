package com.ceiba.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;

public class CheckoutPage {
    // Atributos driver para usar webdriver en selenium y wait para esperas explicitas
    private WebDriver driver;
    private WebDriverWait wait;

    // Localizadores del formulario de informacion
    private By firstNameInput = By.id("first-name");
    private By lastNameInput = By.id("last-name");
    private By postalCodeInput = By.id("postal-code");
    private By continueButton = By.id("continue");

    // Localizadores del resumen de precios (Checkout: Overview)
    private By subtotalLabel = By.className("summary_subtotal_label");
    private By taxLabel = By.className("summary_tax_label");
    private By totalLabel = By.className("summary_total_label");

    // Localizadores de finalizacion de compra
    private By finishButton = By.id("finish");
    private By confirmationHeader = By.className("complete-header");

    // Localizador de mensaje de error en formulario de checkout
    private By errorMessageLabel = By.cssSelector("[data-test='error']");

    //Constructor para driver y wait
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillCustomerInformation(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(postalCodeInput).sendKeys(postalCode);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public BigDecimal getSubtotal() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(subtotalLabel)).getText();
        return extractAmount(text);
    }

    public BigDecimal getTax() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(taxLabel)).getText();
        return extractAmount(text);
    }

    public BigDecimal getTotal() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(totalLabel)).getText();
        return extractAmount(text);
    }

    private BigDecimal extractAmount(String labelText) {
        String numericPart = labelText.substring(labelText.indexOf("$") + 1).trim();
        return new BigDecimal(numericPart).setScale(2, RoundingMode.HALF_UP);
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationHeader)).getText().trim();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageLabel)).getText().trim();
    }
}
