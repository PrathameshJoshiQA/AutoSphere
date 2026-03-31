package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import io.qameta.allure.Attachment;
import io.qameta.allure.testng.AllureTestNg;

@Listeners({AllureTestNg.class})
public class BaseTest {
	
	protected RemoteWebDriver driver;
	
	@BeforeMethod
	public void setup() {
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
	    if (ITestResult.FAILURE == result.getStatus()) {
	        saveScreenshot(driver);
	    }
	    if (driver != null) {
	        driver.quit();
	    }
	}

	@Attachment(value = "Screenshot", type = "image/png")
	public byte[] saveScreenshot(WebDriver driver) {
	    return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
	}

	

}
