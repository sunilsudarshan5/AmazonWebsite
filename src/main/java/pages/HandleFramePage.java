package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HandleFramePage {
	
	private WebDriver driver;
	private By firstFrame = By.id("frame1");
	private By secondFrame = By.id("frame2");
	private By headingText = By.id("sampleHeading");
	
	public HandleFramePage(WebDriver driver) {
		this.driver=driver;
	}
	
	private void openFrameURL() {
		driver.get("https://demoqa.com/frames");
	}
	
	public String getFirstFrameText() {
		openFrameURL();
		driver.switchTo().frame(driver.findElement(firstFrame));
		String text = driver.findElement(headingText).getText();
		driver.switchTo().defaultContent();
		return text;
	}
	
	public String getSecondFrameText() {
		openFrameURL();
		driver.switchTo().frame(driver.findElement(secondFrame));
		String text = driver.findElement(headingText).getText();
		driver.switchTo().defaultContent();
		return text;
	}
	
}
