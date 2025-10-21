package pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class HandleWindowAndTabsPage {
	
	public WebDriver driver;
	private By newTab = By.id("tabButton");
	private By message = By.id("sampleHeading");
	private By newWindow = By.id("windowButton");
	
	
	public HandleWindowAndTabsPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void openURL() {
		driver.get("https://demoqa.com/browser-windows");
	}
	
	public void handleNewTab() {
		openURL();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(newTab));
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		for(String childTab : child) {
			if(!childTab.equalsIgnoreCase(parent)) {
				driver.switchTo().window(childTab);
			}	
		}
	}
	
	public String getNewTabText() {
		return driver.findElement(message).getText();
	}
	
	public void handleNewWindow() {
		openURL();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(newWindow));
		String parent = driver.getWindowHandle();
		Set<String> child = driver.getWindowHandles();
		for(String childWindow : child) {
			if(!childWindow.equalsIgnoreCase(parent)) {
				driver.switchTo().window(childWindow);
			}
		}
	}
	
	public String getNewWindowText() {
		return driver.findElement(message).getText();
	}
	
}
