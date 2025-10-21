package base;

import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;

import utils.ConfigurationFileReader;
import utils.ExtentReport;
import utils.InitiateBrowser;
import utils.Screenshots;
import utils.Wait;

public class BaseTest {

	public WebDriver driver;
	public HomePage homePage;
	public LoginPage loginPage;
	public CartPage cartPage;
	private ExtentTest extentTest;
	private ExtentReports extentReports;
	
	@BeforeClass
	public void setUpReport() {
		extentReports = ExtentReport.getReport();	
	}
	
	@BeforeMethod
	public void setUp(Method method) {
		extentTest = extentReports.createTest(method.getName());
		driver = InitiateBrowser.initBrowser();
		int implicitWait = Integer.parseInt(System.getProperty("implicitWait", ConfigurationFileReader.get("config", "implicitWait")));
		Wait.implicitWaitforPage(driver, implicitWait);
		driver.manage().window().maximize();
		driver.get(System.getProperty("amazonUrl", ConfigurationFileReader.get("config", "amazonUrl")));
		homePage = new HomePage(driver);
		loginPage = new LoginPage(driver);
		cartPage = new CartPage(driver);
		homePage.clickOnContinueShoppingButton();
	}

	@AfterMethod
	public void closeBrowser(ITestResult result) {
		
		if(result.getStatus()==ITestResult.FAILURE) {
			extentTest.log(Status.FAIL, "Test Case Failed is "+result.getName()); 
			extentTest.log(Status.FAIL, "Test Case Failed is "+result.getThrowable());
			
			String testName = result.getName();
			String error = result.getThrowable().getMessage().split("\n")[0];
			
			String screenshotLocation = Screenshots.captureScreenshot(driver, testName, error);	
			extentTest.log(Status.FAIL, MediaEntityBuilder.createScreenCaptureFromPath(screenshotLocation).build());
		}else if(result.getStatus()==ITestResult.SUCCESS) {
			extentTest.log(Status.PASS, "Test Case Passed is "+result.getName());
			
		}else if(result.getStatus()==ITestResult.SKIP) {
			extentTest.log(Status.SKIP, "Test Case Skip is "+result.getName());
		}
		driver.quit();
	}
	
	@AfterClass
	public void tearDown() {
		extentReports.flush();	
	}

}
