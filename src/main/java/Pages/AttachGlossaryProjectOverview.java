package Pages;

import org.openqa.selenium.WebDriver;
import Pages.projectCreationandAssignment;


public class AttachGlossaryProjectOverview extends BasePage{

	public AttachGlossaryProjectOverview(WebDriver driver) {
		super(driver);
	}

	public void taskOverViewGlossary()  
	{
		// creating object of the project creation class to reuse the method
		projectCreationandAssignment createproject = new projectCreationandAssignment(driver);
		createproject.InhouseProjectCreation();
		
	}
	
	
	

}
