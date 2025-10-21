package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ConfigurationFileReader;
import utils.Wait;

public class CartPage {
	
	private WebDriver driver;
	int explicitWait = Integer.parseInt(System.getProperty("explicitWait", ConfigurationFileReader.get("config", "explicitWait")));
	
	@FindBy(xpath = "//input[@id='add-to-cart-button']")
	private WebElement addToCartButton;
	
	@FindBy(xpath = "//div/span[contains(@class,'nav-cart-1')]")
	private WebElement cartCount;
	
	@FindBy(xpath = "(//div/a[contains(@class,'a-link-normal')]/h2/span)[1]")
	private WebElement productName;
	
	@FindBy(xpath = "//h4[@class='a-text-normal']/descendant::span[3]")
	private WebElement productNameformCart;
	
	@FindBy(xpath = "//a[@id='nav-cart']")
	private WebElement cartButton;
	
	@FindBy(xpath = "//input/following-sibling::span[contains(@id,'attachSiNoCoverage-announce')]")
	private List<WebElement> skipButton;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}	
	
	public void addProductToCart(WebDriver driver, int index) {
		productName.click();
		
		List<String> tabs = new ArrayList<String>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(index));
		addToCartButton.click();	
	}
	
	public String getProductNameBeforeCartAdd() {
		return productName.getText().split(",")[0];
	}
	
	public String getCartCount() {
		return cartCount.getText();
	}
	
	public void clickCartIcon() {
		Wait.explicitWaitForElement(driver, explicitWait, cartButton).click();;
	}
	
	public void clickSkipButton() {
		if(!skipButton.isEmpty() && skipButton.get(0).isDisplayed()) {
			skipButton.get(0).click();
		}
	}
	
	public String getProductNameFromCart() {
		return productNameformCart.getText().split(",")[0];
	}
	
}
