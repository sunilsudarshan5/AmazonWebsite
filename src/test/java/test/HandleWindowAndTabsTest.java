package test;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.LoggerHelper;

public class HandleWindowAndTabsTest extends BaseTest {
	
	private static final Logger log = LoggerHelper.getLog(HandleWindowAndTabsTest.class);
	
	@Test(priority = 1)
	public void verifyNewTab() {
		handleWindowAndTabsPage.handleNewTab();
		Assert.assertEquals(handleWindowAndTabsPage.getNewTabText(), "This is a sample page");
		log.info("new tab text should be displayed --> expected: {}, actual: {}",handleWindowAndTabsPage.getNewTabText(),"This is a sample page");
	}
	
	@Test(priority = 2)
	public void verifyNewWindow() {
		handleWindowAndTabsPage.handleNewWindow();
		Assert.assertEquals(handleWindowAndTabsPage.getNewWindowText(), "This is a sample page");
		log.info("new window text should be displayed --> expected: {}, actual: {}",handleWindowAndTabsPage.getNewWindowText(),"This is a sample page");
	}
	
}
