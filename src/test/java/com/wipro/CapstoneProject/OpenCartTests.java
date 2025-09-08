package com.wipro.CapstoneProject;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoblaze.CartCheckoutProcess;
import com.demoblaze.ProductDetailsNavigation;
import com.demoblaze.TestBase;
import com.demoblaze.UserAccount;
import utilities.ConfigReader;

public class OpenCartTests extends TestBase {

    String username = ConfigReader.getProperty("username");
    String password = ConfigReader.getProperty("password");

    @Test
    public void testSignUpLoginLogout() throws InterruptedException {
        UserAccount user = new UserAccount(driver);

        //Try SignUp
        String alertMsg = user.signUp(username, password);

        //Handle alert message
        if (alertMsg.contains("This user already exist.")) {
            System.out.println("User already exists → Proceeding with login...");
        } else if (alertMsg.contains("Sign up successful")) {
            System.out.println("New user created → Proceeding with login...");
        } else {
            Assert.fail("Unexpected signup alert: " + alertMsg);
        }

        //Login with given credentials
        user.login(username, password);

        //Verify login worked
        boolean loginStatus = user.isLoginSuccessful(username);
        Assert.assertTrue(loginStatus, "Login failed — Welcome message not found!");
        System.out.println("Login successful for user: " + username);

        
    }
    
    
    @Test(priority = 4)
    public void testAddProductsFromAllCategoriesAndCheckout() throws InterruptedException {
        ProductDetailsNavigation productNav = new ProductDetailsNavigation(driver);
        UserAccount user = new UserAccount(driver);

        // Add from each category
        productNav.addProductToCart("Phones", "Samsung galaxy s6");
        productNav.addProductToCart("Laptops", "Sony vaio i5");
        productNav.addProductToCart("Monitors", "Apple monitor 24");

        // Go to cart
        productNav.goToCart();

        // Checkout
        CartCheckoutProcess checkout = new CartCheckoutProcess(driver);
        checkout.checkout("Avinash", "India", "Ghaziabad", "12345678901234", "12", "2025");
        
        //Logout
        user.logout();
    }

}
