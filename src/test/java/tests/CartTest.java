package tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ConfigurationFileReader;
import utils.LoggerHelper;

public class CartTest extends BaseTest{
	
	private static final Logger log = LoggerHelper.getLog(CartTest.class);
	
	@Test(priority = 1)
	public void verifyProductAddedToCart() {
		
		String searchItem = System.getProperty("searchItemSecond", ConfigurationFileReader.get("testdata", "searchItemSecond"));
		homePage.searchProduct(searchItem);
		log.info("verify to add product in cart");
		String actualResult = homePage.getSearchResultText().replace("\"", "");
		Assert.assertEquals(actualResult, searchItem, "search product result mismatch");
		cartPage.addProductToCart(driver, 1);
		Assert.assertEquals(cartPage.getCartCount(), "1");	
		log.info("Product should be adde in Card and count shaould be 1 --> expected: {}, atual: {}",cartPage.getCartCount(), "1");
	}
	
	@Test(priority = 2)
	public void verifyProductVisibleInCart() {
		
		String searchItem = System.getProperty("searchItemSecond", ConfigurationFileReader.get("testdata", "searchItemSecond"));
		homePage.searchProduct(searchItem);
		String productNameBeforCartAdd = cartPage.getProductNameBeforeCartAdd();
		log.info("verify to add product in cart");
		String actualResult = homePage.getSearchResultText().replace("\"", "");
		Assert.assertEquals(actualResult, searchItem, "search product result mismatch");
		cartPage.addProductToCart(driver, 1);
		cartPage.clickSkipButton();
		cartPage.clickCartIcon();
		String productNameAfterCartAdd= cartPage.getProductNameFromCart();
		Assert.assertEquals(productNameBeforCartAdd, productNameAfterCartAdd, "Product name is mismatched");
		log.info("Product name should be same --> expected: {}, actual: {}",productNameBeforCartAdd, productNameAfterCartAdd);
		
	}
	
}
