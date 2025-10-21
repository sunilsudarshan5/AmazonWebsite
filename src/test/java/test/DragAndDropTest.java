package test;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.LoggerHelper;

public class DragAndDropTest extends BaseTest{
	
	private static final Logger log = LoggerHelper.getLog(DragAndDropTest.class);
	
	@Test
	public void testDragDropFile() {
		dragandDropPage.dragByOffset(100, 50);
		log.info("file should be dragdrop from one place to another");
	}
	
}
