package endToEndSelenium.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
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

import endToEndSelenium.TestComponents.BaseTest;
import endToEndSelenium.pageObjects.CartPage;
import endToEndSelenium.pageObjects.CheckoutPage;
import endToEndSelenium.pageObjects.ConfirmationPage;
import endToEndSelenium.pageObjects.LandingPage;
import endToEndSelenium.pageObjects.OrdersPage;
import endToEndSelenium.pageObjects.ProductCatalogue;


public class SubmitOrder extends BaseTest{

	
	String productName = "ZARA COAT 3";

        @Test(dataProvider="getData", groups={"purchase"})
		public void submitOrder(HashMap<String, String> input) throws InterruptedException, IOException, AWTException {
		
		//System.out.println(landingPage);
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("Email"), input.get("pass"));
	//	List<WebElement> products = productCatalogue.getProductList();
		
//		Robot robot = new Robot();
//		robot.keyPress(KeyEvent.VK_ENTER);
//		robot.keyRelease(KeyEvent.VK_ENTER);
		
		productCatalogue.addProductToCart(input.get("productName"));
		Thread.sleep(2000);
		String toastMessage = productCatalogue.getToastMessage();
		
		Assert.assertEquals(toastMessage, "Product Added To Cart");
		CartPage cart = productCatalogue.goToCartPage();
		Thread.sleep(2000);
		Boolean match =cart.verifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cart.goToCheckout();
		checkoutPage.selectDropDown("India");
		ConfirmationPage cofirmationPage = checkoutPage.goToConfirmPage();
		String ThankYouText = cofirmationPage.verifyThankPageText();
		Assert.assertTrue(ThankYouText.equalsIgnoreCase("Thankyou for the order.")	);
	//	getScreenshot(input.get("productName"));
		
	}
      @Test(dependsOnMethods={"submitOrder"}, groups= {"purchase"})
     //   @Test(enabled=false)
        public void VerifyOrderName() {
        	ProductCatalogue productCatalogue = landingPage.loginApplication("deepak_kumar@gmail.com", "Deep@123");
        	OrdersPage orderPage = productCatalogue.goToOrders();
        	String  order = orderPage.getOrderName();
        	Assert.assertEquals(productName, order);
        }

}

