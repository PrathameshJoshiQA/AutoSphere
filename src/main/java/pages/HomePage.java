package pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.LogUtils;
import utils.ScreenshotUtils;

public class HomePage extends BasePage{
	//RemoteWebDriver driver;
	
	public HomePage(RemoteWebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "input.desktop-searchBar")
	private WebElement searchBox;
	
	@FindBy(css = "span.myntraweb-sprite.desktop-iconSearch.sprites-search")
	WebElement searchButton;
	
	public void searchProduct(String productName)
	{
		searchBox.clear();
		ScreenshotUtils.captureStep(driver, "Cleared search box");
		searchBox.sendKeys(productName);
		LogUtils.attachLog("Entered product: " + productName);
		ScreenshotUtils.captureStep(driver, "Entered product: " + productName);
		searchButton.click();
		LogUtils.attachLog("Clicked search button");
		ScreenshotUtils.captureStep(driver, "Clicked search button");
	    

	}

	}


