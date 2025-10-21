package test;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.LoggerHelper;

public class HandleFrameTest extends BaseTest{
	
	private static final Logger log = LoggerHelper.getLog(HandleFrameTest.class);
	
	@Test(priority = 1)
	public void verifyFirstFrame() {
		Assert.assertEquals(framePage.getFirstFrameText(),"This is a sample page", "Frame text dose not match");
		log.info("Verifying text on frame --> expected: {}, actual: {}", framePage.getFirstFrameText(),"This is a sample page");
	}
	
	@Test(priority = 2)
	public void verifySecondFrame() {
		Assert.assertEquals(framePage.getSecondFrameText(), "This is a sample page", "Frame text dose not match");
		log.info("Verifying text on frame --> expected: {}, actual: {}", framePage.getSecondFrameText(), "This is a sample page");
	}
	
}
