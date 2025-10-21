package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ConfigurationFileReader;
import utils.Wait;

public class HomePage {
	
	private WebDriver driver;
	int explicitWait = Integer.parseInt(System.getProperty("explicitWait", ConfigurationFileReader.get("config", "explicitWait")));
	
	@FindBy(xpath = "//button[text()='Continue shopping']")
	private WebElement continueShopping;
	
	@FindBy(xpath = "//a/span[text()='All']")
	private WebElement allText;
	
	@FindBy(id = "twotabsearchtextbox")
	private WebElement searchBar;
	
	@FindBy(id = "nav-search-submit-button")
	private WebElement searchButton;
	
	@FindBy(xpath = "//h2/span[contains(@class,'a-color-state')]")
	private WebElement searchItem;
	
	@FindBy(xpath = "//a[contains(@href,'/deals')]")
	private WebElement todayDealLink;
	
	@FindBy(xpath = "//a/span[contains(text(),'Today')]")
	private WebElement todayDealText;
	
	@FindBy(xpath = "//a[contains(text(),'Customer Service')]")
	private WebElement customerServiceLink;
	
	
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickOnContinueShoppingButton() {
		Wait.explicitWaitForElement(driver, explicitWait, continueShopping).click();
	}
	
	public String getAllText() {
		return allText.getText();
	}
	
	public String getAmazonPageTitle() {
		return driver.getTitle();
	}
	
	public HomePage searchProduct(String productName) {
		searchBar.sendKeys(productName);
		searchButton.click(); 
		return this;
	}
	
	public String getSearchResultText() {
		return searchItem.getText();
	}
	
	public void clickOnTodayDealLink() {
		Wait.explicitWaitForElement(driver, explicitWait, todayDealLink).click();;
	}
	
	public boolean isTodayDealTextDispalyed() {
		return todayDealText.isDisplayed();
	}
	
	public void clickCustomerServiceLink() {
		customerServiceLink.click();
	}
	
	public String getCustomerServicePageTitle() {
		return driver.getTitle();
	}
}
