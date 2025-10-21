package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class InitiateBrowser {
	
	public static WebDriver initBrowser() {
		String browser = System.getProperty("browser", ConfigurationFileReader.get("config", "browser")).toLowerCase().trim();
		boolean headless = Boolean.parseBoolean(System.getProperty("headless", ConfigurationFileReader.get("config", "headless")));

		switch (browser) {
			case "firefox":
				System.setProperty("webdriver.gecko.driver", "C:\\Users\\sunilkumar06\\eclipse-workspace\\AmazonAutomationProject\\drivers\\geckodriver.exe");
				FirefoxOptions firefox = new FirefoxOptions();
				if(headless) {
					firefox.addArguments("-headless");
				}
				return new FirefoxDriver(firefox);
			case "edge":
				System.setProperty("webdriver.edge.driver", "C:\\Users\\sunilkumar06\\eclipse-workspace\\AmazonAutomationProject\\drivers\\msedgedriver.exe");
				EdgeOptions edge = new EdgeOptions();
				if(headless) {
					edge.addArguments("--headless=new");
				}
				return new EdgeDriver(edge);
			case "chrome":
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\sunilkumar06\\eclipse-workspace\\AmazonAutomationProject\\drivers\\chromedriver.exe");
				ChromeOptions chrome = new ChromeOptions();
				if(headless) {
					chrome.addArguments("--headless=new");
					chrome.addArguments("--no-sandbox", "--disable-dev-shm-usage");
				}
				return new ChromeDriver(chrome);
			default:
				System.out.println("Please provide browser name");
				return null;
		}
	}
}
