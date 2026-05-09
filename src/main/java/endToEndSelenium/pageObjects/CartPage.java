package endToEndSelenium.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import endToEndSelenium.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".totalRow button")
	WebElement checkout;
	By CartSection = By.cssSelector(".cartSection h3");
	
	public Boolean verifyProductDisplay(String productName) {
		
		
		waitForElementToAppear(CartSection);
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean temp = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText()
				 .trim().equalsIgnoreCase(productName));
	
	    return temp;
	}
       public CheckoutPage goToCheckout() {
		
		checkout.click();
		return new CheckoutPage(driver);
	}
	
	
	
}
