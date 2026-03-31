package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.SearchResultPage;
import utils.ExcelUtils;
import utils.LogUtils;
import utils.ScreenshotUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;

@Epic("Search Module")
@Feature("Product Search")
public class SearchTest extends BaseTest{
	
	
	@DataProvider(name="searchData")
	@Description("Simple Allure test to check imports")
	public Object[][] getSearchData()
	{
		return ExcelUtils.readExcel("src/test/resources/testdata/SearchData.xlsx","Sheet1");
	}
	@Test(dataProvider = "searchData")
	public void verifySearchResults(String keyword)
	{
		HomePage homePage = new HomePage(driver);
        homePage.searchProduct(keyword);
        
        LogUtils.attachLog("Search results page loaded");
        ScreenshotUtils.captureStep(driver, "Search results page loaded");

        System.out.println("Keyword from Excel: " + keyword);
        SearchResultPage resultsPage = new SearchResultPage(driver);

        int count = resultsPage.getResultCount();
        LogUtils.attachLog("Number of products found: " + count);
        System.out.println("Number of products found for " + keyword + ": " + count);

        boolean containsKeyword = resultsPage.verifyResultContain(keyword);
        LogUtils.attachLog("Verified keyword presence: " + keyword);
        ScreenshotUtils.captureStep(driver, "Verified keyword presence: " + keyword);

        Assert.assertTrue(containsKeyword, "Search results do not contain the keyword: " + keyword);

	}
	
	 @Step("Attach message: {message}")
	    public void attachMessage(String message) {
	        System.out.println(message);
	    }


}
