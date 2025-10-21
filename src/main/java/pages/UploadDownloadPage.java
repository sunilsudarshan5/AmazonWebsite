package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UploadDownloadPage {
	
	WebDriver driver;
	private By uploadInput = By.id("uploadFile");
	private By downloadInput = By.id("downloadButton");
	private By uploadedFile = By.id("uploadedFilePath");
	
	public UploadDownloadPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void openURL() {
		driver.get("https://demoqa.com/upload-download");
	}
	
	public void uploadFile() {
		openURL();
		WebElement uploadFile = driver.findElement(uploadInput);
		uploadFile.sendKeys("C:\\Users\\sunilkumar06\\Downloads\\Test File.txt");
	}
	
	public boolean isUploadedFileDisplayed() {
		return driver.findElement(uploadedFile).isDisplayed();
	}
	
	public void downloadFile() {
		openURL();
		driver.findElement(downloadInput).click();
	}
		
}
