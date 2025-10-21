package tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ConfigurationFileReader;
import utils.LoggerHelper;

public class HomeTest extends BaseTest {
	
	private static final Logger log = LoggerHelper.getLog(HomeTest.class);
	
	@Test(priority = 1)
	public void verifyHomePage() {
		Assert.assertEquals(homePage.getAllText(), "Alls", "All text not matching");
		log.info("Verifying 'All' text on homepage --> expected: {}, actual: {}",homePage.getAllText(),"Alls");
	}
	
	@Test(priority = 2)
	public void verifyAmazonHomePageTitle() {
		Assert.assertTrue(homePage.getAmazonPageTitle().contains("Amazon"),"Amazon Page title not found");
		log.info("checking Amazon Page Title --> expected: {}, actual: {}", homePage.getAmazonPageTitle().contains("Amazon"), "Amazon");
	}
	
	@Test(priority = 3)
	public void verifySearchItem() {
		String searchItem = System.getProperty("searchItem", ConfigurationFileReader.get("testdata", "searchItem"));
		homePage.searchProduct(searchItem);
		log.info("Searching product in search bar field");
		String actualResult = homePage.getSearchResultText().replace("\"", "");
		Assert.assertEquals(actualResult, searchItem, "search product result mismatch");
		log.info("verifying search product --> expected: {}, actual: {}",actualResult,searchItem);
	}
	
	@Test(priority = 4)
	public void verifyDealPage() {
		homePage.clickOnTodayDealLink();
		Assert.assertTrue(homePage.isTodayDealTextDispalyed(),"Today Deals is not displayed");
		log.info("Today Deals text should displayed",homePage.isTodayDealTextDispalyed());
	}
	
	@Test(priority = 5)
	public void verifyCustomerServicePage() {
		homePage.clickCustomerServiceLink();
		Assert.assertTrue(homePage.getCustomerServicePageTitle().contains("Help"), "Help text is not found");
		log.info("checking customer service page title --> expected: {}, actual: {}",homePage.getCustomerServicePageTitle().contains("Help"),"Help");
	}
}
