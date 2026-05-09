package endToEndSelenium.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import endToEndSelenium.pageObjects.CartPage;
import endToEndSelenium.pageObjects.OrdersPage;

public class AbstractComponent {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@routerlink='/dashboard/cart']")
	WebElement cart;
	
	@FindBy(css="[routerlink=\"/dashboard/myorders\"]")
	WebElement Orders;
	
	public AbstractComponent(WebDriver driver) {
		this.driver = driver;
		
	}

	public void waitForElementToAppear(By findBy) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForElementToDisappear(WebElement ele) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}
	
public void waitForWebElementToAppear(WebElement ele) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
		wait.until(ExpectedConditions.visibilityOf(ele));
		
	}
public void waitForElementToBeClickable(WebElement ele) {
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
	wait.until(ExpectedConditions.elementToBeClickable(ele));
	
}


	
	public CartPage goToCartPage() {
		
		cart.click();
		return new CartPage(driver);

	}
	
	public OrdersPage goToOrders() {
		
		waitForWebElementToAppear(Orders);
		Orders.click();
		OrdersPage ordersPage = new OrdersPage(driver);
		return ordersPage;
	}
	
	
	
	
	

}
