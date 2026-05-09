package endToEndSelenium.Tests;

import endToEndSelenium.TestComponents.Retry;
import org.testng.AssertJUnit;
import org.testng.IRetryAnalyzer;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

//import com.sun.net.httpserver.Authenticator.Retry;

import endToEndSelenium.TestComponents.BaseTest;
import endToEndSelenium.pageObjects.CartPage;
import endToEndSelenium.pageObjects.CheckoutPage;
import endToEndSelenium.pageObjects.ConfirmationPage;
import endToEndSelenium.pageObjects.LandingPage;
import endToEndSelenium.pageObjects.ProductCatalogue;
import endToEndSelenium.TestComponents.*;

public class ErrorValidations extends BaseTest{

        @Test(retryAnalyzer = Retry.class)
		public void LoginErrorValidation() throws InterruptedException, IOException {
	
		landingPage.loginApplication("deepak_kumar1@gmail.com", "Deep@123");
		AssertJUnit.assertEquals(landingPage.getErrorMessage(), "Incorrect email1 or password.");
		
		
	}	@Test
        public void ProductErrorValidation() throws InterruptedException {
		
        String productName = "ZARA COAT 3";
    	ProductCatalogue productCatalogue = landingPage.loginApplication("deepak_kumar@gmail.com", "Deep@123");

		
		productCatalogue.addProductToCart(productName);
		Thread.sleep(2000);
	
		CartPage cart = productCatalogue.goToCartPage();
	
		Boolean match =cart.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
	}

}

