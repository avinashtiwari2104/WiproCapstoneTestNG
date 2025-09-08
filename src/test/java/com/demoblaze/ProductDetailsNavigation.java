package com.demoblaze;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailsNavigation {
    private WebDriverWait wait;

    // Locators
    private By homeLink = By.xpath("//a[text()='Home ']");
    private By addToCartButton = By.xpath("//a[text()='Add to cart']");
    private By cartLink = By.id("cartur");

    // Category locators
    private By phonesCategory = By.xpath("//a[text()='Phones']");
    private By laptopsCategory = By.xpath("//a[text()='Laptops']");
    private By monitorsCategory = By.xpath("//a[text()='Monitors']");

    public ProductDetailsNavigation(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Navigate to product by name and add to cart
    public void addProductToCart(String category, String productName) throws InterruptedException {
        // Go Home
        wait.until(ExpectedConditions.elementToBeClickable(homeLink)).click();

        // Open category
        if (category.equalsIgnoreCase("Phones")) {
        	Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(phonesCategory)).click();
        } else if (category.equalsIgnoreCase("Laptops")) {
        	Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(laptopsCategory)).click();
        } else if (category.equalsIgnoreCase("Monitors")) {
        	Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(monitorsCategory)).click();
        }

        // Click product
        Thread.sleep(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(productName))).click();

        // Add to cart
        Thread.sleep(1000);
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();

        // Handle alert
        Thread.sleep(1000);
        wait.until(ExpectedConditions.alertIsPresent()).accept();

        System.out.println("Added " + productName + " from category: " + category);
    }

    // Go to cart page
    public void goToCart() throws InterruptedException {
    	Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }
}
