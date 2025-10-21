package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class InitiateBrowser {
	
	public static WebDriver initBrowser() {
		String browser = System.getProperty("browser", ConfigurationFileReader.get("config", "browser")).toLowerCase().trim();

		switch (browser) {
			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				return new FirefoxDriver();
			case "edge":
				WebDriverManager.edgedriver().setup();
				return new EdgeDriver();
			case "chrome":
				WebDriverManager.chromedriver().setup();
				return new ChromeDriver();
			default:
				System.out.println("Please provide browser name");
				return null;
		}
	}
}
