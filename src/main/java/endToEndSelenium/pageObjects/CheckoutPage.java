package endToEndSelenium.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import endToEndSelenium.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	
	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement countrydrp;

	@FindBy(css=".action__submit")
	WebElement submit;
 
	@FindBy(css=".ta-results .ta-item")
	List<WebElement> dropOptions;
	
	By locator = By.cssSelector(".ta-results .ta-item");
	public void selectDropDown(String countryName) {
		
		countrydrp.sendKeys(countryName);
		waitForElementToAppear(locator);
		WebElement opInd = dropOptions.stream().filter(op->op.getText().equalsIgnoreCase(countryName)).findFirst().orElse(null);
		waitForWebElementToAppear(opInd);
		opInd.click();
		
	}
	public ConfirmationPage goToConfirmPage() {
		submit.click();
		return new ConfirmationPage(driver);
	}
	
}
