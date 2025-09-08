package com.demoblaze;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserAccount {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By signUpButton = By.id("signin2");
    private By signUpUsername = By.id("sign-username");
    private By signUpPassword = By.id("sign-password");
    private By signUpSubmit = By.xpath("//button[text()='Sign up']");

    private By loginButton = By.id("login2");
    private By loginUsername = By.id("loginusername");
    private By loginPassword = By.id("loginpassword");
    private By loginSubmit = By.xpath("//button[text()='Log in']");

    private By welcomeText = By.id("nameofuser");
    //private By logoutButton = By.id("logout2");

    
    public UserAccount(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //SignUp
    public String signUp(String username, String password) throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(signUpButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(signUpUsername)).clear();
        Thread.sleep(1000);
        driver.findElement(signUpUsername).sendKeys(username);
        driver.findElement(signUpPassword).clear();
        Thread.sleep(1000);
        driver.findElement(signUpPassword).sendKeys(password);
        driver.findElement(signUpSubmit).click();

        //Handle alert (Success OR User already exists)
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertText = alert.getText();
        System.out.println("SignUp Alert: " + alertText);
        Thread.sleep(2000);
        alert.accept();
        return alertText;
    }

    //Login
    public void login(String username, String password) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Ensure signup modal is closed if still visible
        try {
            WebElement signUpModal = driver.findElement(By.id("signInModal"));
            if (signUpModal.isDisplayed()) {
                WebElement closeBtn = signUpModal.findElement(By.xpath(".//button[@class='close']"));
                closeBtn.click();
                wait.until(ExpectedConditions.invisibilityOf(signUpModal));
            }
        } catch (Exception e) {
        	e.printStackTrace();
        }

        // If login modal is already visible, skip clicking login link
        try {
            WebElement loginModal = driver.findElement(By.id("logInModal"));
            if (loginModal.isDisplayed()) {
                System.out.println("Login modal already open, skipping click on Login link");
            } else {
                wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
            }
        } catch (Exception e) {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        }

        // Fill credentials
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginUsername)).clear();
        Thread.sleep(1000);
        driver.findElement(loginUsername).sendKeys(username);
        driver.findElement(loginPassword).clear();
        Thread.sleep(1000);
        driver.findElement(loginPassword).sendKeys(password);

        // Click login button
        Thread.sleep(1000);
        driver.findElement(loginSubmit).click();
    }



    // Verify Login Success
    public boolean isLoginSuccessful(String username) {
        try {
            String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeText)).getText();
            System.out.println("Welcome message: " + actualText);
            return actualText.equals("Welcome " + username);
        } catch (Exception e) {
            return false;
        }
    }
    
    //Logout
    public void logout() {
        try {
            
        	//Close all visible modals (order modal, details form, etc.)
            List<WebElement> modals = driver.findElements(
                By.xpath("//div[contains(@class,'modal') and contains(@style,'display: block')]//button[text()='Close']")
            );
            for (WebElement modal : modals) {
                wait.until(ExpectedConditions.elementToBeClickable(modal)).click();
            }
            System.out.println("All modals closed.");

            //Navigate to homepage (optional, if required)
            WebElement homeLink = wait.until(ExpectedConditions.elementToBeClickable(By.id("nava")));
            homeLink.click();
            System.out.println("Navigated to homepage.");

            //Locate logout button
            WebElement logoutBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("logout2")));

            //Scroll logout button into view
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", logoutBtn);

            //Try normal click first
            try {
                wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
                System.out.println("Logout successful with normal click.");
            } catch (Exception e) {
                //If intercepted, click with JavaScript
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutBtn);
                System.out.println("Logout successful with JavaScript click.");
            }

        } catch (Exception e) {
            System.out.println("Logout failed: " + e.getMessage());
        }
    }

    
}
