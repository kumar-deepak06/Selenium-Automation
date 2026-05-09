package endToEndSelenium.Tests;

import io.github.bonigarcia.wdm.WebDriverManager;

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

import endToEndSelenium.pageObjects.LandingPage;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		String productName = "ZARA COAT 3";
	
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.manage().window().maximize();
		LandingPage landingPage = new LandingPage(driver);
		driver.findElement(By.id("userEmail")).sendKeys("deepak_kumar@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Deep@123");
		driver.findElement(By.className("login-btn")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3000));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod = products.stream().filter(product->product.findElement(By.cssSelector("b"))
				         .getText().contains(productName)).findFirst().orElse(null);
		
		prod.findElement(By.cssSelector(" .card-body button:last-of-type")).click();
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		Thread.sleep(2000);

		Assert.assertEquals(driver.findElement(By.id("toast-container")).getText(), "Product Added To Cart");
		driver.findElement(By.xpath("//*[@routerlink='/dashboard/cart']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean temp = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText()
				 .trim().equalsIgnoreCase(productName));
	
	     Assert.assertTrue(temp);
		
		driver.findElement(By.cssSelector(".totalRow button")).click();
		driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys("India");
	
	
		By locator = By.cssSelector(".ta-results .ta-item");
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		List<WebElement> dropOptions= driver.findElements(By.cssSelector(".ta-results .ta-item"));
		
		WebElement opInd = dropOptions.stream().filter(op->op.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		wait.until(ExpectedConditions.visibilityOf(opInd));
			opInd.click();
			
		driver.findElement(By.cssSelector(".action__submit")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated( By.cssSelector(".hero-primary")));
		Assert.assertTrue(driver.findElement(By.cssSelector(".hero-primary"))
				.getText().equalsIgnoreCase("Thankyou for the order."));
		driver.close();
	}

}
