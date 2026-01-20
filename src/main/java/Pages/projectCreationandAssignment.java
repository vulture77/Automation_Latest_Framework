package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class projectCreationandAssignment extends BasePage {
	
	//Locators
	
	By createProjectLink = By.xpath("//a[contains(.,'Create Project')]");
	

	public projectCreationandAssignment(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public void InhouseProjectCreation() 
	
	{
	    WebElement createlink = wait.until(ExpectedConditions.elementToBeClickable(createProjectLink));
		createlink.click();
		
	}

}
