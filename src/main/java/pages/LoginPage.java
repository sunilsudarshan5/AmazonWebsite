package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ConfigurationFileReader;
import utils.Wait;

public class LoginPage {
	
	private WebDriver driver;
	private Actions actions;
	int explicitWait = Integer.parseInt(System.getProperty("explicitWait", ConfigurationFileReader.get("config", "explicitWait")));
	
	@FindBy(xpath = "//a[contains(@href,'/ap/signin')]/span[contains(text(),'Account & Lists')]")
	private WebElement accountLink;
	
	@FindBy(xpath = "//a[contains(@href,'/ap/signin') and @rel='nofollow']")
	private WebElement signInButton;
	
	@FindBy(name = "email")
	private WebElement enterMobNo;
	
	@FindBy(xpath = "//input[contains(@class,'a-button-input')]")
	private WebElement continueButton;
	
	@FindBy(name = "password")
	private WebElement enterPassword;
	
	@FindBy(xpath = "//span[@id='auth-signin-button']")
	private WebElement submitButton;
	
	@FindBy(xpath = "//div/span[contains(text(),'Enter verification code')]")
	private WebElement enterVerificationCodeText;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void hoverOnAccountAndClickSignin() {
		actions = new Actions(driver);
		actions.moveToElement(accountLink).perform();
		signInButton.click();
	}
	
	public String getSignInPageURL() {
		return driver.getCurrentUrl();
	}
	
	public void enterEmailIdOrMobileNo(String mobNo) {
		enterMobNo.sendKeys(mobNo);
	}
	
	public void clickOnContinueButton() {
		Wait.explicitWaitForElement(driver, explicitWait, continueButton).click();
	}
	
	public boolean isProceedToCreateAnAccountButtonDisplayed() {
		return continueButton.isDisplayed();
	}
	
	public void enterPassword(String pass) {
		enterPassword.sendKeys(pass);
	}
	
	public void clickSubmitButton() {
		Wait.explicitWaitForElement(driver, explicitWait, submitButton).click();
	}
	
	public String getVerificationCodeText() {
		return enterVerificationCodeText.getText();
	}
	
}
