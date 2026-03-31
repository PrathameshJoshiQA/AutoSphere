package pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultPage {
RemoteWebDriver driver;
	
	public SearchResultPage(RemoteWebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css = "h3.product-brand")
	List<WebElement> productBrand;
	
	@FindBy(xpath = "//h4[@class='product-product']")
    private List<WebElement> productNames;
	
	public boolean verifyResultContain(String keyword)
	{
		for (WebElement product : productNames) {
			System.out.println(product.getText());
			if(product.getText().toLowerCase().contains(keyword.toLowerCase()))
				return true;
		}
		return false;
	}

	public int getResultCount()
	{
		return productNames.size();
	}
	
	
}
