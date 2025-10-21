package utils;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wait {

	public static void implicitWaitforPage(WebDriver driver, int times) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(times));
	}

	public static WebElement explicitWaitForElement(WebDriver driver, int times, WebElement locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(times));
		return wait.until(ExpectedConditions.visibilityOf(locator));
	}
	public static WebElement explicitWaitForElementClickbale(WebDriver driver, int times, WebElement locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(times));
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
}
