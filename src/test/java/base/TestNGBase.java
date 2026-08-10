package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import constants.Constant;
import constants.Constants;
import utilities.ScreenshotUtility;

public class TestNGBase {
	
	public WebDriver driver;
	
	Properties prop;
	FileInputStream f;
	
	
	@BeforeMethod(alwaysRun = true)
	@Parameters("browser")
	public void initializeBrowser(@Optional("chrome") String browser) throws Exception {
		try {
			prop = new Properties();
			f= new FileInputStream(Constants.CONFIGFILE);
			prop.load(f); //built in function to load properties file
	
			if (browser.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browser.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else {
				throw new Exception("Invalid browsername");
			}
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(prop.getProperty("url"));
			driver.manage().window().maximize();
			
		} catch (Exception e) {
			System.out.println("=========================================");
			System.out.println("CRASH IN @BeforeMethod! HERE IS THE ERROR:");
			System.out.println("=========================================");
			e.printStackTrace();
			throw e; // Rethrow so TestNG still knows it failed
		}
	}


	@AfterMethod(alwaysRun = true)
	public void driverQuit(ITestResult iTestResult) throws IOException {
		// Only take a screenshot if it failed AND the driver successfully initialized
		if (iTestResult.getStatus() == ITestResult.FAILURE && driver != null) {
			ScreenshotUtility screenShot = new ScreenshotUtility();
			screenShot.getScreenshot(driver, iTestResult.getName());
		}
		
		// Only quit if driver actually exists
		if (driver != null) {
			driver.quit();
		}
	}
	
//error shown
}
