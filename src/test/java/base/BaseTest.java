package base;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.DragAndDropPage;
import pages.HandleFramePage;
import pages.HandleWindowAndTabsPage;
import pages.UploadDownloadPage;

import java.lang.reflect.Method;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import utils.ConfigurationFileReader;
import utils.InitiateBrowser;
import utils.Screenshots;
import utils.Wait;

public class BaseTest {

	public WebDriver driver;
	public final Logger log = LogManager.getLogger(this.getClass());
	public HandleFramePage framePage;
	public DragAndDropPage dragandDropPage;
	public UploadDownloadPage uploadDownloadPage;
	public HandleWindowAndTabsPage handleWindowAndTabsPage;
	
	@BeforeMethod
	public void setUp(Method method) {

		driver = InitiateBrowser.initBrowser();
		int implicitWait = Integer
				.parseInt(System.getProperty("implicitWait", ConfigurationFileReader.get("config", "implicitWait")));
		Wait.implicitWaitforPage(driver, implicitWait);
		driver.manage().window().maximize();
		framePage = new HandleFramePage(driver);
		dragandDropPage = new DragAndDropPage(driver);
		uploadDownloadPage = new UploadDownloadPage(driver);
		handleWindowAndTabsPage = new HandleWindowAndTabsPage(driver);
	}

	@AfterMethod
	public void closeBrowser(ITestResult result) {
		
		if(result.getStatus()==ITestResult.FAILURE) {
			Screenshots.captureScreenshot(driver,result.getName());
	        System.out.println("Failed: " + result.getName());
		}else if(result.getStatus()==ITestResult.SUCCESS) {
			 System.out.println("Passed: " + result.getName());	
		}
		
		
		if (driver != null) {
			driver.quit();
			log.info("Driver quit");
		}
	}
}
