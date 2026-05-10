package endToEndSelenium.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import endToEndSelenium.pageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	//Testing github webhook integration with jenkins
	public WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException {
		
		Properties prop = new Properties();
FileInputStream fis = new FileInputStream(System.getProperty("user.dir") +"\\src\\main\\java"
		+ "\\endToEndSelenium\\resources\\GlobalData.properties");
		prop.load(fis);
     String browserName = System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		// prop.getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome")) {
        WebDriverManager.chromedriver().setup();
          ChromeOptions options = new ChromeOptions();
     // if(browserName.contains("headless")) 
//         options.addArguments("headless");
//         options.addArguments("--window-size=1920,1080");
//         options.addArguments("--start-maximized");
        
      //  driver.manage().window().setSize(new Dimension(1440,900));
	  // driver = new ChromeDriver(options);	
	    driver = new ChromeDriver();
	    driver.manage().window().maximize();
			
	}
		return driver;
	}
		
	
	@BeforeMethod(alwaysRun=true)
	 public  LandingPage launchApplication() throws IOException {
		 
		 try {
			driver = initializeDriver();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		landingPage = new LandingPage(driver);
			landingPage.goTO();
		return landingPage;
	 }
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		driver.close();
	}
	// data provider here
	@DataProvider
	public Object[][] getData() throws IOException {
		
		//return new Object[][] {{"deepak@gmail.com", "Deep@2486", "ZARA COAT 3"}, 
			             //      {"deepak_kumar@gmail.com","Deep@123", "ADIDAS ORIGINAL"}};
		List<HashMap<String, String>> data = getJsonToMap("C:\\Users\\DEEPAK KUMAR\\eclipse-workspace\\EndToEndSelenium"
				+ "\\src\\test\\java\\endToEndSelenium\\data\\PurchaseOrder.json");
		
		     return new Object [][] {{data.get(0)}, {data.get(1)}};
	}
	// json to list of hashmap conversion method
	
	@SuppressWarnings("deprecation")
	public List<HashMap<String, String>> getJsonToMap(String filepath) throws IOException {
		
     String jsonContent = 
FileUtils.readFileToString(new File(filepath), StandardCharsets.UTF_8);

      ObjectMapper mapper = new ObjectMapper();
      List<HashMap<String, String>> data =  
    		  mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){
	                              });
	 return data;
}
	public String getScreenshot(String testcaseName, WebDriver driver) throws IOException {
		
		String filepath = System.getProperty("user.dir") + "\\EndToEndSelenium"
   	           	+ "\\test-output\\Screeshots\\" + testcaseName+ ".png";
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
	   File source = ts.getScreenshotAs(OutputType.FILE);
	   FileUtils.copyFile(source, new File(filepath));
	   return filepath;
	}
	
	
}
