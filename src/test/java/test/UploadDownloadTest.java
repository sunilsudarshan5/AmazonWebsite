package test;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.LoggerHelper;

public class UploadDownloadTest extends BaseTest{
	
	private static final Logger log = LoggerHelper.getLog(UploadDownloadTest.class);
	
	@Test(priority = 1)
	public void verifyUploadFile() {
		uploadDownloadPage.uploadFile();
		Assert.assertTrue(uploadDownloadPage.isUploadedFileDisplayed(), "File is not uploaded");
		log.info("File should be uploaded ", uploadDownloadPage.isUploadedFileDisplayed());
	}
	
	@Test(priority = 2)
	public void testDownloadFile() {
		uploadDownloadPage.downloadFile();
		log.info("File should be downloaded ");
	}
	
}
