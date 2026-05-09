package endToEndSelenium.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import endToEndSelenium.AbstractComponents.AbstractComponent;
import org.openqa.selenium.JavascriptExecutor;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	public LandingPage(WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(css="input.login-btn")
	WebElement login;
	
	@FindBy(css=".toast-bottom-right")
	WebElement ErrorMessage;
	
	public ProductCatalogue loginApplication(String email, String pass) {
		
		userEmail.sendKeys(email);
		password.sendKeys(pass);
		waitForElementToBeClickable(login);
		
		login.click();
//		JavascriptExecutor  js = (JavascriptExecutor)driver;
//		js.executeScript("arguments[0].click", login);
		return new ProductCatalogue(driver);
	}
	
	public void goTO() {
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
	public String getErrorMessage() {
		
		waitForWebElementToAppear(ErrorMessage);
		return ErrorMessage.getText();
	}
	

}
