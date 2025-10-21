package tests;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ConfigurationFileReader;
import utils.LoggerHelper;

public class LoginTest extends BaseTest{
	
	private static final Logger log = LoggerHelper.getLog(LoginTest.class);
	
	@Test(priority = 1)
	public void verifySignInPage() {
		loginPage.hoverOnAccountAndClickSignin();
		Assert.assertTrue(loginPage.getSignInPageURL().contains("signin"));
		log.info("Verifying 'Sign-in' text on sign in page --> expected: {}, actual: {}",loginPage.getSignInPageURL().contains("signin"),"signin");
	}
	
	@Test(priority = 2)
	public void verifyLoginFlowTillPasswordEntry() {
		loginPage.hoverOnAccountAndClickSignin();
		String username = System.getProperty("username", ConfigurationFileReader.get("testdata", "username"));
		loginPage.enterEmailIdOrMobileNo(username);
		loginPage.clickOnContinueButton();
		
		String pass = System.getProperty("password", ConfigurationFileReader.get("testdata", "password"));
		loginPage.enterPassword(pass);
		loginPage.clickSubmitButton();
		
		String verificationCodeText = System.getProperty("verificationCodeText", ConfigurationFileReader.get("testdata", "verificationCodeText"));
		Assert.assertEquals(loginPage.getVerificationCodeText(),verificationCodeText, "verification code text is mismatched");
		log.info("Enter credential and verification code text should be displayed --> expected: {}, actual: {}",loginPage.getVerificationCodeText(),verificationCodeText);
	}
	
	@Test(priority = 3)
	public void verifyLoginWithInvalidEmail() {
		loginPage.hoverOnAccountAndClickSignin();
		String invalidUsername = System.getProperty("inValidUsername", ConfigurationFileReader.get("testdata", "inValidUsername"));
		loginPage.enterEmailIdOrMobileNo(invalidUsername);
		loginPage.clickOnContinueButton();
		Assert.assertTrue(loginPage.isProceedToCreateAnAccountButtonDisplayed(),"Proceed to create an account button is not displayed");
		log.info("Enter invalid email and text should be show like Proceed to create an account button is not displayed",loginPage.isProceedToCreateAnAccountButtonDisplayed());
	}
	
}
