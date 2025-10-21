package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropPage {

	private WebDriver driver;
	private By dragBox = By.id("dragBox");


	public DragAndDropPage(WebDriver driver)
	{	
		this.driver = driver;	
	}

	public void open()
	{ 
		driver.get("https://demoqa.com/dragabble");
	}

	public void dragByOffset(int x, int y)
	{	
		open();
		WebElement box = driver.findElement(dragBox);
		Actions actions = new Actions(driver);
		actions.dragAndDropBy(box, x, y).perform();
	}
}
