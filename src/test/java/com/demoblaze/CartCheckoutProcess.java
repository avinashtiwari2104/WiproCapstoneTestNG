package com.demoblaze;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartCheckoutProcess {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");
    private By purchaseButton = By.xpath("//button[text()='Purchase']");
    private By okButton = By.xpath("//button[text()='OK']");

    public CartCheckoutProcess(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void checkout(String name, String country, String city, String card, String month, String year) throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
        
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(name);
        Thread.sleep(1000);
        driver.findElement(countryField).sendKeys(country);
        Thread.sleep(1000);
        driver.findElement(cityField).sendKeys(city);
        Thread.sleep(1000);
        driver.findElement(cardField).sendKeys(card);
        Thread.sleep(1000);
        driver.findElement(monthField).sendKeys(month);
        Thread.sleep(1000);
        driver.findElement(yearField).sendKeys(year);
        Thread.sleep(1000);
        
        driver.findElement(purchaseButton).click();

        // Confirm success message
        wait.until(ExpectedConditions.elementToBeClickable(okButton)).click();

        System.out.println("Checkout completed successfully!");
    }
}
