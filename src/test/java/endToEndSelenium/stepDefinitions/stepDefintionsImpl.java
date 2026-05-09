package endToEndSelenium.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.AssertJUnit;

import endToEndSelenium.TestComponents.BaseTest;
import endToEndSelenium.pageObjects.CartPage;
import endToEndSelenium.pageObjects.CheckoutPage;
import endToEndSelenium.pageObjects.ConfirmationPage;
import endToEndSelenium.pageObjects.LandingPage;
import endToEndSelenium.pageObjects.ProductCatalogue;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefintionsImpl extends BaseTest{
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage cofirmationPage;
	
	@Given("I landed on ecommerce page")
	public void I_landed_on_ecommerce_page() throws IOException {
		
		landingPage=launchApplication();
	}
	
	@Given("^Logged in with (.+) and password (.+)$")
	public void Logged_in_with_name_and_password(String username, String password) {
		
		 productCatalogue = landingPage.loginApplication(username, password);
	}
	 @When("^I add product (.+) to cart$")
	public void I_add_product_to_cart(String productname) throws InterruptedException {
		// List<WebElement> products = productCatalogue.getProductList();
		 productCatalogue.addProductToCart(productname);
		 Thread.sleep(2000);
	}
	 
	 @When("^checkout (.+) and submit the order$")
	 public void checkout_productname_and_submit_the_order(String productname) throws InterruptedException {
		 
		 CartPage cart = productCatalogue.goToCartPage();
			Thread.sleep(2000);
			Boolean match =cart.verifyProductDisplay(productname);
			Assert.assertTrue(match);
			CheckoutPage checkoutPage = cart.goToCheckout();
			checkoutPage.selectDropDown("India");
			 cofirmationPage = checkoutPage.goToConfirmPage();
	 }
	 @Then("{string} message is displayed on the confirmation page")
	 public void message_is_displayed_on_the_confirmation_page(String str) {
		 String ThankYouText = cofirmationPage.verifyThankPageText();
			Assert.assertTrue(ThankYouText.equalsIgnoreCase(str)	);
			driver.close();
	 }
	 @Then("{string} error message is displayed")
	 public void error_message_is_displayed(String string) {
		 AssertJUnit.assertEquals(landingPage.getErrorMessage(), "Incorrect email or password.");
		 driver.close();
	 }


}
